package androidx.emoji2.text;

import android.graphics.Rect;
import android.view.View;
import r0.AbstractC2057L;
import r0.C2090y;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public int f5955a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5956b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5957c;

    public e(AbstractC2057L abstractC2057L) {
        this.f5955a = Integer.MIN_VALUE;
        this.f5957c = new Rect();
        this.f5956b = abstractC2057L;
    }

    public static e a(AbstractC2057L abstractC2057L, int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                return new C2090y(abstractC2057L, 1);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return new C2090y(abstractC2057L, 0);
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i6);

    public e(g gVar) {
        this.f5955a = 0;
        this.f5957c = new l();
        this.f5956b = gVar;
    }
}
