package androidx.work.impl.constraints.trackers;

import J0.n;
import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f6647f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final T0.a f6648a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f6649b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6650c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f6651d = new LinkedHashSet();
    public Object e;

    static {
        n.e("ConstraintTracker");
    }

    public d(Context context, T0.a aVar) {
        this.f6649b = context.getApplicationContext();
        this.f6648a = aVar;
    }

    public abstract Object a();

    public final void b(O0.b bVar) {
        synchronized (this.f6650c) {
            try {
                if (this.f6651d.remove(bVar) && this.f6651d.isEmpty()) {
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Object obj) {
        synchronized (this.f6650c) {
            try {
                Object obj2 = this.e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.e = obj;
                    ((T0.b) ((g2.e) this.f6648a).f21499n).execute(new A1.d(this, new ArrayList(this.f6651d), 24, false));
                }
            } finally {
            }
        }
    }

    public abstract void d();

    public abstract void e();
}
