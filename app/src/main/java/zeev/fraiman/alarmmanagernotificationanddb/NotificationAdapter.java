package zeev.fraiman.alarmmanagernotificationanddb;

import android.content.Context;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

public class NotificationAdapter extends ListAdapter<NotificationItem, NotificationAdapter.ViewHolder> {

    public interface OnDeleteClickListener {
        void onDeleteClick(@NonNull NotificationItem item);
    }

    private final OnDeleteClickListener deleteClickListener;

    public NotificationAdapter(@NonNull OnDeleteClickListener deleteClickListener) {
        super(DIFF_CALLBACK);
        this.deleteClickListener = deleteClickListener;
    }

    private static final DiffUtil.ItemCallback<NotificationItem> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<>() {
                @Override
                public boolean areItemsTheSame(
                        @NonNull NotificationItem oldItem,
                        @NonNull NotificationItem newItem
                ) {
                    return oldItem.getId() == newItem.getId();
                }

                @Override
                public boolean areContentsTheSame(
                        @NonNull NotificationItem oldItem,
                        @NonNull NotificationItem newItem
                ) {
                    return oldItem.equals(newItem);
                }
            };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notification, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position), deleteClickListener);
    }

    public static final class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView messageTextView;
        private final TextView timeTextView;
        private final MaterialButton deleteButton;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            messageTextView = itemView.findViewById(R.id.itemMessageTextView);
            timeTextView = itemView.findViewById(R.id.itemTimeTextView);
            deleteButton = itemView.findViewById(R.id.deleteReminderButton);
        }

        void bind(@NonNull NotificationItem item, @NonNull OnDeleteClickListener listener) {
            Context context = itemView.getContext();
            messageTextView.setText(item.getMessage());
            timeTextView.setText(formatDateTime(context, item.getTriggerTime()));
            deleteButton.setOnClickListener(v -> listener.onDeleteClick(item));
        }

        private static String formatDateTime(@NonNull Context context, long timeMillis) {
            return DateUtils.formatDateTime(
                    context,
                    timeMillis,
                    DateUtils.FORMAT_SHOW_DATE
                            | DateUtils.FORMAT_SHOW_TIME
                            | DateUtils.FORMAT_SHOW_YEAR
                            | DateUtils.FORMAT_ABBREV_MONTH
            );
        }
    }
}
