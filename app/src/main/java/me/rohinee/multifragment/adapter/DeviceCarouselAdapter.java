package me.rohinee.multifragment.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import me.rohinee.multifragment.R;
import me.rohinee.multifragment.model.DeviceInfo;
import java.util.List;

public class DeviceCarouselAdapter extends RecyclerView.Adapter<DeviceCarouselAdapter.CarouselViewHolder> {

    private final List<DeviceInfo> deviceInfoList;
    private final OnCarouselItemClickListener listener;

    public interface OnCarouselItemClickListener {
        void onCarouselItemClick(DeviceInfo deviceInfo, int position);
    }

    public DeviceCarouselAdapter(List<DeviceInfo> deviceInfoList, OnCarouselItemClickListener listener) {
        this.deviceInfoList = deviceInfoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarouselViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_carousel_card, parent, false);
        return new CarouselViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarouselViewHolder holder, int position) {
        DeviceInfo deviceInfo = deviceInfoList.get(position);
        holder.bind(deviceInfo, position, deviceInfoList.size(), listener);
    }

    @Override
    public int getItemCount() {
        return deviceInfoList != null ? deviceInfoList.size() : 0;
    }

    public static class CarouselViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitle;
        private TextView tvValue;
        private TextView tvDescription;
        private TextView tvPositionIndicator;

        public CarouselViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_carousel_title);
            tvValue = itemView.findViewById(R.id.tv_carousel_value);
            tvDescription = itemView.findViewById(R.id.tv_carousel_description);
            tvPositionIndicator = itemView.findViewById(R.id.tv_position_indicator);
        }

        public void bind(final DeviceInfo deviceInfo, final int position, int totalItems, 
                        final OnCarouselItemClickListener listener) {
            tvTitle.setText(deviceInfo.getTitle());
            tvValue.setText(deviceInfo.getValue());
            tvDescription.setText(deviceInfo.getDescription());
            tvPositionIndicator.setText((position + 1) + " / " + totalItems);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onCarouselItemClick(deviceInfo, position);
                    }
                }
            });
        }
    }
}
