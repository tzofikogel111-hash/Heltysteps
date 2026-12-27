package com.example.heltysteps;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WeightChartView extends View {

    private List<WeightRecord> records = new ArrayList<>();
    private Paint linePaint;
    private Paint pointPaint;
    private Paint textPaint;
    private Paint gridPaint;

    public WeightChartView(Context context) {
        super(context);
        init();
    }

    public WeightChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public WeightChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.parseColor("#4F46E5"));
        linePaint.setStrokeWidth(6f);
        linePaint.setStyle(Paint.Style.STROKE);

        pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        pointPaint.setColor(Color.parseColor("#4F46E5"));
        pointPaint.setStyle(Paint.Style.FILL);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.parseColor("#6B7280"));
        textPaint.setTextSize(32f);

        gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gridPaint.setColor(Color.parseColor("#E5E7EB"));
        gridPaint.setStrokeWidth(2f);
        gridPaint.setStyle(Paint.Style.STROKE);
    }

    public void setRecords(List<WeightRecord> records) {
        this.records = records != null ? records : new ArrayList<WeightRecord>();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (records.isEmpty()) {
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText("אין עדיין נתוני שקילה", getWidth() / 2f, getHeight() / 2f, textPaint);
            return;
        }

        int width = getWidth();
        int height = getHeight();
        int padding = 60;

        float minWeight = Float.MAX_VALUE;
        float maxWeight = Float.MIN_VALUE;

        for (int i = 0; i < records.size(); i++) {
            float w = records.get(i).getWeight();
            if (w < minWeight) minWeight = w;
            if (w > maxWeight) maxWeight = w;
        }

        if (minWeight == maxWeight) {
            minWeight -= 5f;
            maxWeight += 5f;
        }

        float range = maxWeight - minWeight;
        if (range <= 0) range = 1f;

        float chartWidth = width - (padding * 2);
        float chartHeight = height - (padding * 2);

        // Draw horizontal grid lines
        for (int i = 0; i <= 3; i++) {
            float y = padding + (chartHeight / 3f) * i;
            canvas.drawLine(padding, y, width - padding, y, gridPaint);
            float val = maxWeight - (range / 3f) * i;
            textPaint.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(String.format(Locale.getDefault(), "%.1f", val), padding - 10, y + 10, textPaint);
        }

        if (records.size() == 1) {
            float x = width / 2f;
            float y = height / 2f;
            canvas.drawCircle(x, y, 12f, pointPaint);
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(String.format(Locale.getDefault(), "%.1f ק״ג", records.get(0).getWeight()), x, y - 25, textPaint);
            return;
        }

        Path path = new Path();
        float[] xCoords = new float[records.size()];
        float[] yCoords = new float[records.size()];

        for (int i = 0; i < records.size(); i++) {
            WeightRecord record = records.get(i);
            float x = padding + (chartWidth / (records.size() - 1)) * i;
            float normalizedWeight = (record.getWeight() - minWeight) / range;
            float y = padding + chartHeight - (normalizedWeight * chartHeight);

            xCoords[i] = x;
            yCoords[i] = y;

            if (i == 0) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
        }

        canvas.drawPath(path, linePaint);

        for (int i = 0; i < records.size(); i++) {
            canvas.drawCircle(xCoords[i], yCoords[i], 10f, pointPaint);
            textPaint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(String.format(Locale.getDefault(), "%.1f", records.get(i).getWeight()), xCoords[i], yCoords[i] - 20, textPaint);
        }
    }
}
