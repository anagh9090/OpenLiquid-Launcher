package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class Guideline extends View {

    /* renamed from: k, reason: collision with root package name */
    public boolean f5602k;

    public Guideline(Context context) {
        super(context);
        this.f5602k = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z5) {
        this.f5602k = z5;
    }

    public void setGuidelineBegin(int i6) {
        d dVar = (d) getLayoutParams();
        if (this.f5602k && dVar.f5643a == i6) {
            return;
        }
        dVar.f5643a = i6;
        setLayoutParams(dVar);
    }

    public void setGuidelineEnd(int i6) {
        d dVar = (d) getLayoutParams();
        if (this.f5602k && dVar.f5645b == i6) {
            return;
        }
        dVar.f5645b = i6;
        setLayoutParams(dVar);
    }

    public void setGuidelinePercent(float f6) {
        d dVar = (d) getLayoutParams();
        if (this.f5602k && dVar.f5647c == f6) {
            return;
        }
        dVar.f5647c = f6;
        setLayoutParams(dVar);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5602k = true;
        super.setVisibility(8);
    }
}
