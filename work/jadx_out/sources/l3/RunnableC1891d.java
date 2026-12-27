package l3;

import com.luutinhit.launcher6.f3;
import java.util.ArrayList;

/* renamed from: l3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1891d implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22307k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1893f f22308l;

    public /* synthetic */ RunnableC1891d(C1893f c1893f, int i6) {
        this.f22307k = i6;
        this.f22308l = c1893f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5;
        boolean z6;
        boolean compareAndSet;
        switch (this.f22307k) {
            case 0:
                if (!this.f22308l.f22323o) {
                    ArrayList arrayList = new ArrayList(this.f22308l.f22314d);
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        InterfaceC1892e interfaceC1892e = (InterfaceC1892e) obj;
                        if (this.f22308l.f22327s) {
                            interfaceC1892e.q();
                        } else {
                            interfaceC1892e.a();
                        }
                    }
                    return;
                }
                return;
        }
        do {
            try {
                this.f22308l.f22332x.set(false);
                if (!this.f22308l.f22323o) {
                    C1893f.a(this.f22308l);
                    if (this.f22308l.f22332x.get()) {
                    }
                }
                if (!z5) {
                    if (!z6) {
                        if (compareAndSet) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            } finally {
                this.f22308l.f22331w.set(false);
                if (this.f22308l.f22332x.get() && !this.f22308l.f22323o && this.f22308l.f22331w.compareAndSet(false, true)) {
                    f3.f18262o.execute(this);
                }
            }
        } while (!this.f22308l.f22323o);
    }
}
