package r2;

import V1.D;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k extends LifecycleCallback {

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f23894l;

    public k(V1.f fVar) {
        super(fVar);
        this.f23894l = new ArrayList();
        fVar.c("TaskOnStopCallback", this);
    }

    public static k i(FragmentActivity fragmentActivity) {
        k kVar;
        V1.f b2 = LifecycleCallback.b(fragmentActivity);
        synchronized (b2) {
            try {
                kVar = (k) ((D) b2).U(k.class, "TaskOnStopCallback");
                if (kVar == null) {
                    kVar = new k(b2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        synchronized (this.f23894l) {
            try {
                ArrayList arrayList = this.f23894l;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    i iVar = (i) ((WeakReference) obj).get();
                    if (iVar != null) {
                        iVar.b();
                    }
                }
                this.f23894l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(i iVar) {
        synchronized (this.f23894l) {
            this.f23894l.add(new WeakReference(iVar));
        }
    }
}
