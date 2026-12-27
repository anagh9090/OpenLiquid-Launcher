package u1;

import B1.B0;
import B1.J;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0363Sb;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24282k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC2152h f24283l;

    public /* synthetic */ o(AbstractC2152h abstractC2152h, int i6) {
        this.f24282k = i6;
        this.f24283l = abstractC2152h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24282k) {
            case 0:
                AbstractC2152h abstractC2152h = this.f24283l;
                try {
                    B0 b02 = abstractC2152h.f24275k;
                    b02.getClass();
                    try {
                        J j6 = (J) b02.f300i;
                        if (j6 != null) {
                            j6.C();
                            return;
                        }
                        return;
                    } catch (RemoteException e) {
                        E1.k.i("#007 Could not call remote method.", e);
                        return;
                    }
                } catch (IllegalStateException e4) {
                    C0363Sb.b(abstractC2152h.getContext()).c("BaseAdView.resume", e4);
                    return;
                }
            case 1:
                AbstractC2152h abstractC2152h2 = this.f24283l;
                try {
                    B0 b03 = abstractC2152h2.f24275k;
                    b03.getClass();
                    try {
                        J j7 = (J) b03.f300i;
                        if (j7 != null) {
                            j7.z();
                            return;
                        }
                        return;
                    } catch (RemoteException e6) {
                        E1.k.i("#007 Could not call remote method.", e6);
                        return;
                    }
                } catch (IllegalStateException e7) {
                    C0363Sb.b(abstractC2152h2.getContext()).c("BaseAdView.destroy", e7);
                    return;
                }
            default:
                AbstractC2152h abstractC2152h3 = this.f24283l;
                try {
                    B0 b04 = abstractC2152h3.f24275k;
                    b04.getClass();
                    try {
                        J j8 = (J) b04.f300i;
                        if (j8 != null) {
                            j8.l1();
                            return;
                        }
                        return;
                    } catch (RemoteException e8) {
                        E1.k.i("#007 Could not call remote method.", e8);
                        return;
                    }
                } catch (IllegalStateException e9) {
                    C0363Sb.b(abstractC2152h3.getContext()).c("BaseAdView.pause", e9);
                    return;
                }
        }
    }
}
