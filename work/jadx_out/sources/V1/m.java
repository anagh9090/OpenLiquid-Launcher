package V1;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.ads.Xs;
import java.util.concurrent.atomic.AtomicReference;
import r.C2040f;

/* loaded from: classes.dex */
public final class m extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f3713l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f3714m;

    /* renamed from: n, reason: collision with root package name */
    public final Xs f3715n;

    /* renamed from: o, reason: collision with root package name */
    public final T1.e f3716o;

    /* renamed from: p, reason: collision with root package name */
    public final C2040f f3717p;

    /* renamed from: q, reason: collision with root package name */
    public final C0135d f3718q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f fVar, C0135d c0135d) {
        super(fVar);
        T1.e eVar = T1.e.f3187d;
        this.f3714m = new AtomicReference(null);
        this.f3715n = new Xs(Looper.getMainLooper(), 1, false);
        this.f3716o = eVar;
        this.f3717p = new C2040f(0);
        this.f3718q = c0135d;
        fVar.c("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void c(int i6, int i7, Intent intent) {
        AtomicReference atomicReference = this.f3714m;
        B b2 = (B) atomicReference.get();
        C0135d c0135d = this.f3718q;
        if (i6 != 1) {
            if (i6 == 2) {
                int c6 = this.f3716o.c(a(), T1.f.f3188a);
                if (c6 == 0) {
                    atomicReference.set(null);
                    Xs xs = c0135d.f3702x;
                    xs.sendMessage(xs.obtainMessage(3));
                    return;
                } else if (b2 != null) {
                    if (b2.f3670b.f3177l == 18 && c6 == 18) {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else if (i7 == -1) {
            atomicReference.set(null);
            Xs xs2 = c0135d.f3702x;
            xs2.sendMessage(xs2.obtainMessage(3));
            return;
        } else if (i7 == 0) {
            if (b2 != null) {
                int i8 = 13;
                if (intent != null) {
                    i8 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                }
                T1.b bVar = new T1.b(1, i8, null, b2.f3670b.toString());
                atomicReference.set(null);
                c0135d.h(bVar, b2.f3669a);
                return;
            }
            return;
        }
        if (b2 != null) {
            atomicReference.set(null);
            c0135d.h(b2.f3670b, b2.f3669a);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void d(Bundle bundle) {
        B b2;
        if (bundle != null) {
            AtomicReference atomicReference = this.f3714m;
            if (bundle.getBoolean("resolving_error", false)) {
                b2 = new B(new T1.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1));
            } else {
                b2 = null;
            }
            atomicReference.set(b2);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e() {
        if (!this.f3717p.isEmpty()) {
            this.f3718q.a(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        B b2 = (B) this.f3714m.get();
        if (b2 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", b2.f3669a);
        T1.b bVar = b2.f3670b;
        bundle.putInt("failed_status", bVar.f3177l);
        bundle.putParcelable("failed_resolution", bVar.f3178m);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        this.f3713l = true;
        if (!this.f3717p.isEmpty()) {
            this.f3718q.a(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        this.f3713l = false;
        C0135d c0135d = this.f3718q;
        c0135d.getClass();
        synchronized (C0135d.f3686B) {
            try {
                if (c0135d.f3699u == this) {
                    c0135d.f3699u = null;
                    c0135d.f3700v.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i6;
        T1.b bVar = new T1.b(13, null);
        AtomicReference atomicReference = this.f3714m;
        B b2 = (B) atomicReference.get();
        if (b2 == null) {
            i6 = -1;
        } else {
            i6 = b2.f3669a;
        }
        atomicReference.set(null);
        this.f3718q.h(bVar, i6);
    }
}
