package J1;

import E1.k;
import I0.j;
import R0.f;
import android.os.RemoteException;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.C8;
import com.google.android.gms.internal.ads.J8;
import u1.InterfaceC2154j;

/* loaded from: classes.dex */
public final class b extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public boolean f1779k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView.ScaleType f1780l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1781m;

    /* renamed from: n, reason: collision with root package name */
    public j f1782n;

    /* renamed from: o, reason: collision with root package name */
    public f f1783o;

    public final synchronized void a(f fVar) {
        this.f1783o = fVar;
        if (this.f1781m) {
            ImageView.ScaleType scaleType = this.f1780l;
            C8 c8 = ((e) fVar.f2873l).f1792l;
            if (c8 != null && scaleType != null) {
                try {
                    c8.p0(new d2.b(scaleType));
                } catch (RemoteException unused) {
                    k.f();
                }
            }
        }
    }

    public InterfaceC2154j getMediaContent() {
        return null;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        C8 c8;
        this.f1781m = true;
        this.f1780l = scaleType;
        f fVar = this.f1783o;
        if (fVar != null && (c8 = ((e) fVar.f2873l).f1792l) != null && scaleType != null) {
            try {
                c8.p0(new d2.b(scaleType));
            } catch (RemoteException unused) {
                k.f();
            }
        }
    }

    public void setMediaContent(InterfaceC2154j interfaceC2154j) {
        boolean U5;
        C8 c8;
        this.f1779k = true;
        j jVar = this.f1782n;
        if (jVar != null && (c8 = ((e) jVar.f1536l).f1792l) != null) {
            try {
                c8.Q0(null);
            } catch (RemoteException unused) {
                k.f();
            }
        }
        if (interfaceC2154j != null) {
            try {
                J8 b2 = interfaceC2154j.b();
                if (b2 != null) {
                    if (interfaceC2154j.a()) {
                        U5 = b2.N(new d2.b(this));
                    } else {
                        if (interfaceC2154j.e()) {
                            U5 = b2.U(new d2.b(this));
                        }
                        removeAllViews();
                    }
                    if (U5) {
                        return;
                    }
                    removeAllViews();
                }
            } catch (RemoteException unused2) {
                removeAllViews();
                k.f();
            }
        }
    }
}
