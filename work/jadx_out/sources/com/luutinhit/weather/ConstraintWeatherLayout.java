package com.luutinhit.weather;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;

/* loaded from: classes.dex */
public class ConstraintWeatherLayout extends ConstraintLayout {

    /* renamed from: k, reason: collision with root package name */
    public final int f20786k;

    /* renamed from: l, reason: collision with root package name */
    public final int f20787l;

    public ConstraintWeatherLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getMetrics(new DisplayMetrics());
            Point point = new Point();
            if (f3.f18260m) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
            this.f20786k = point.x;
            this.f20787l = point.y;
        }
    }

    public void setBackground(int i6) {
        try {
            Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), i6);
            if (decodeResource != null) {
                int width = decodeResource.getWidth();
                decodeResource.getHeight();
                int i7 = this.f20786k;
                if (width > i7) {
                    decodeResource = Bitmap.createScaledBitmap(decodeResource, i7, this.f20787l, true);
                }
                setBackground(new BitmapDrawable(getResources(), decodeResource));
            }
        } catch (Throwable unused) {
            setBackgroundResource(R.drawable.weather_background_default);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        ObjectAnimator duration = ObjectAnimator.ofInt(drawable, "alpha", 0, 255).setDuration(600L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.start();
    }
}
