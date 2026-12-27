package V1;

import W1.AbstractC0140e;
import W1.C0142g;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.Xs;

/* loaded from: classes.dex */
public final class t implements r2.b {

    /* renamed from: k, reason: collision with root package name */
    public final C0135d f3736k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3737l;

    /* renamed from: m, reason: collision with root package name */
    public final C0133b f3738m;

    /* renamed from: n, reason: collision with root package name */
    public final long f3739n;

    /* renamed from: o, reason: collision with root package name */
    public final long f3740o;

    public t(C0135d c0135d, int i6, C0133b c0133b, long j6, long j7) {
        this.f3736k = c0135d;
        this.f3737l = i6;
        this.f3738m = c0133b;
        this.f3739n = j6;
        this.f3740o = j7;
    }

    public static C0142g a(o oVar, AbstractC0140e abstractC0140e, int i6) {
        C0142g c0142g;
        W1.C c6 = abstractC0140e.f3860v;
        if (c6 == null) {
            c0142g = null;
        } else {
            c0142g = c6.f3819n;
        }
        if (c0142g != null && c0142g.f3865l) {
            int[] iArr = c0142g.f3867n;
            int i7 = 0;
            if (iArr == null) {
                int[] iArr2 = c0142g.f3869p;
                if (iArr2 != null) {
                    while (i7 < iArr2.length) {
                        if (iArr2[i7] == i6) {
                            return null;
                        }
                        i7++;
                    }
                }
            } else {
                while (i7 < iArr.length) {
                    if (iArr[i7] != i6) {
                        i7++;
                    }
                }
            }
            if (oVar.f3731v < c0142g.f3868o) {
                return c0142g;
            }
        }
        return null;
    }

    @Override // r2.b
    public final void d(r2.l lVar) {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long j6;
        long j7;
        int i12;
        if (this.f3736k.b()) {
            W1.m mVar = (W1.m) W1.l.b().f3898k;
            if (mVar == null || mVar.f3900l) {
                o oVar = (o) this.f3736k.f3698t.get(this.f3738m);
                if (oVar != null) {
                    Object obj = oVar.f3721l;
                    if (obj instanceof AbstractC0140e) {
                        AbstractC0140e abstractC0140e = (AbstractC0140e) obj;
                        boolean z6 = true;
                        int i13 = 0;
                        if (this.f3739n > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        int i14 = abstractC0140e.f3855q;
                        if (mVar != null) {
                            z5 &= mVar.f3901m;
                            int i15 = mVar.f3902n;
                            int i16 = mVar.f3903o;
                            i6 = mVar.f3899k;
                            if (abstractC0140e.f3860v != null && !abstractC0140e.f()) {
                                C0142g a6 = a(oVar, abstractC0140e, this.f3737l);
                                if (a6 != null) {
                                    if (!a6.f3866m || this.f3739n <= 0) {
                                        z6 = false;
                                    }
                                    i16 = a6.f3868o;
                                    z5 = z6;
                                } else {
                                    return;
                                }
                            }
                            i7 = i15;
                            i8 = i16;
                        } else {
                            i6 = 0;
                            i7 = 5000;
                            i8 = 100;
                        }
                        C0135d c0135d = this.f3736k;
                        if (lVar.f()) {
                            i10 = 0;
                        } else {
                            if (lVar.f23898d) {
                                i13 = 100;
                            } else {
                                Exception c6 = lVar.c();
                                if (c6 instanceof U1.d) {
                                    Status status = ((U1.d) c6).f3535k;
                                    int i17 = status.f7100k;
                                    T1.b bVar = status.f7103n;
                                    if (bVar == null) {
                                        i9 = -1;
                                    } else {
                                        i9 = bVar.f3177l;
                                    }
                                    i10 = i9;
                                    i13 = i17;
                                } else {
                                    i13 = 101;
                                }
                            }
                            i10 = -1;
                        }
                        if (z5) {
                            long j8 = this.f3739n;
                            i11 = i8;
                            j6 = j8;
                            j7 = System.currentTimeMillis();
                            i12 = (int) (SystemClock.elapsedRealtime() - this.f3740o);
                        } else {
                            i11 = i8;
                            j6 = 0;
                            j7 = 0;
                            i12 = -1;
                        }
                        Xs xs = c0135d.f3702x;
                        xs.sendMessage(xs.obtainMessage(18, new u(new W1.k(this.f3737l, i13, i10, j6, j7, null, null, i14, i12), i6, i7, i11)));
                    }
                }
            }
        }
    }
}
