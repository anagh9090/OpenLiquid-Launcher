package k;

import O.X;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public Interpolator f21952c;

    /* renamed from: d, reason: collision with root package name */
    public e5.b f21953d;
    public boolean e;

    /* renamed from: b, reason: collision with root package name */
    public long f21951b = -1;

    /* renamed from: f, reason: collision with root package name */
    public final C1853i f21954f = new C1853i(this);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21950a = new ArrayList();

    public final void a() {
        if (!this.e) {
            return;
        }
        ArrayList arrayList = this.f21950a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((X) obj).b();
        }
        this.e = false;
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        ArrayList arrayList = this.f21950a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            X x2 = (X) obj;
            long j6 = this.f21951b;
            if (j6 >= 0) {
                x2.c(j6);
            }
            Interpolator interpolator = this.f21952c;
            if (interpolator != null && (view = (View) x2.f2227a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f21953d != null) {
                x2.d(this.f21954f);
            }
            View view2 = (View) x2.f2227a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
