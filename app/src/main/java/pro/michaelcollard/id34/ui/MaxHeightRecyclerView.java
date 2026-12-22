package pro.michaelcollard.id34.ui;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class MaxHeightRecyclerView extends RecyclerView {
    private static final float MAX_HEIGHT_FRACTION = 0.65f;

    public MaxHeightRecyclerView(@NonNull Context context) {
        super(context);
    }

    public MaxHeightRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public MaxHeightRecyclerView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int mode = MeasureSpec.getMode(heightSpec);
        int size = MeasureSpec.getSize(heightSpec);
        if (mode == MeasureSpec.AT_MOST && size > 0) {
            int maxAllowed = Math.max(1, (int) (size * MAX_HEIGHT_FRACTION));
            heightSpec = MeasureSpec.makeMeasureSpec(maxAllowed, MeasureSpec.AT_MOST);
        } else if (mode == MeasureSpec.UNSPECIFIED) {
            int fallbackMax = Math.max(1, (int) (getResources().getDisplayMetrics().heightPixels * MAX_HEIGHT_FRACTION));
            heightSpec = MeasureSpec.makeMeasureSpec(fallbackMax, MeasureSpec.AT_MOST);
        }
        super.onMeasure(widthSpec, heightSpec);
    }
}
