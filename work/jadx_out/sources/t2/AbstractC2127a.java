package t2;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import c0.AbstractInterpolatorC0226b;
import c0.C0225a;
import w3.a0;

/* renamed from: t2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2127a {

    /* renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f24107a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final C0225a f24108b = new AbstractInterpolatorC0226b(C0225a.f6704d);

    /* renamed from: c, reason: collision with root package name */
    public static final C0225a f24109c = new AbstractInterpolatorC0226b(C0225a.f6703c);

    /* renamed from: d, reason: collision with root package name */
    public static final C0225a f24110d = new AbstractInterpolatorC0226b(C0225a.e);

    /* JADX WARN: Type inference failed for: r0v1, types: [c0.b, c0.a] */
    /* JADX WARN: Type inference failed for: r0v2, types: [c0.b, c0.a] */
    /* JADX WARN: Type inference failed for: r0v3, types: [c0.b, c0.a] */
    static {
        new DecelerateInterpolator();
    }

    public static float a(float f6, float f7, float f8) {
        return a0.a(f7, f6, f8, f6);
    }

    public static float b(float f6, float f7, float f8, float f9, float f10) {
        if (f10 < f8) {
            return f6;
        }
        if (f10 > f9) {
            return f7;
        }
        return a(f6, f7, (f10 - f8) / (f9 - f8));
    }

    public static int c(int i6, float f6, int i7) {
        return Math.round(f6 * (i7 - i6)) + i6;
    }
}
