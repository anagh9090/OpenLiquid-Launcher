package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import com.luutinhit.launcher6.allapps.AllAppsRecyclerView;

/* loaded from: classes.dex */
public class BaseRecyclerViewFastScrollPopup {

    /* renamed from: a, reason: collision with root package name */
    public Resources f16513a;

    /* renamed from: b, reason: collision with root package name */
    public AllAppsRecyclerView f16514b;

    /* renamed from: c, reason: collision with root package name */
    public Drawable f16515c;

    /* renamed from: d, reason: collision with root package name */
    public Rect f16516d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f16517f;
    public Rect g;

    /* renamed from: h, reason: collision with root package name */
    public String f16518h;

    /* renamed from: i, reason: collision with root package name */
    public Paint f16519i;

    /* renamed from: j, reason: collision with root package name */
    public Rect f16520j;

    /* renamed from: k, reason: collision with root package name */
    public float f16521k;

    /* renamed from: l, reason: collision with root package name */
    public ObjectAnimator f16522l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f16523m;

    public final void a(boolean z5) {
        float f6;
        long j6;
        if (this.f16523m != z5) {
            this.f16523m = z5;
            ObjectAnimator objectAnimator = this.f16522l;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (z5) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", f6);
            this.f16522l = ofFloat;
            if (z5) {
                j6 = 200;
            } else {
                j6 = 150;
            }
            ofFloat.setDuration(j6);
            this.f16522l.start();
        }
    }

    @Keep
    public float getAlpha() {
        return this.f16521k;
    }

    @Keep
    public void setAlpha(float f6) {
        this.f16521k = f6;
        this.f16514b.invalidate(this.f16516d);
    }
}
