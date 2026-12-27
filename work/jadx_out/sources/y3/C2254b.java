package y3;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import com.bumptech.glide.e;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;

/* renamed from: y3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2254b extends EdgeEffect {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BouncyRecyclerView f25132a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25133b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2254b(BouncyRecyclerView bouncyRecyclerView, int i6, Context context) {
        super(context);
        this.f25132a = bouncyRecyclerView;
        this.f25133b = i6;
    }

    @Override // android.widget.EdgeEffect
    public final boolean draw(Canvas canvas) {
        return false;
    }

    @Override // android.widget.EdgeEffect
    public final float getDistance() {
        return 0.0f;
    }

    @Override // android.widget.EdgeEffect
    public final boolean isFinished() {
        return true;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i6) {
        boolean z5;
        int height;
        float f6;
        BouncyRecyclerView bouncyRecyclerView = this.f25132a;
        if (!Float.isNaN(bouncyRecyclerView.getFlingAnimationSize()) && i6 != 0 && !bouncyRecyclerView.f19327n1) {
            Integer orientation = bouncyRecyclerView.getOrientation();
            if (orientation != null && orientation.intValue() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                height = bouncyRecyclerView.getWidth();
            } else {
                height = bouncyRecyclerView.getHeight();
            }
            if (height > 0) {
                int i7 = this.f25133b;
                if (z5) {
                    if (i7 != 0 && i7 != 2) {
                        return;
                    }
                } else if (i7 != 1 && i7 != 3) {
                    return;
                }
                if (i7 != 3 && i7 != 2) {
                    f6 = 1.0f;
                } else {
                    f6 = -1.0f;
                }
                float f7 = height * 2.5f;
                float g = e.g(bouncyRecyclerView.getFlingAnimationSize() * f6 * i6, -f7, f7);
                bouncyRecyclerView.f19333t1.b();
                X.e eVar = bouncyRecyclerView.f19333t1;
                eVar.f4016a = g;
                eVar.e();
                int childCount = bouncyRecyclerView.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    bouncyRecyclerView.R(bouncyRecyclerView.getChildAt(i8));
                }
            }
        }
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f6) {
    }

    @Override // android.widget.EdgeEffect
    public final float onPullDistance(float f6, float f7) {
        return 0.0f;
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f6, float f7) {
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
    }
}
