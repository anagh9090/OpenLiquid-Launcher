package com.google.android.gms.internal.ads;

import android.media.Spatializer;

/* loaded from: classes.dex */
public final /* synthetic */ class YF implements Et {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0863kG f11038k;

    public /* synthetic */ YF(C0863kG c0863kG) {
        this.f11038k = c0863kG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0057, code lost:
    
        if (r2 != 3) goto L42;
     */
    @Override // com.google.android.gms.internal.ads.Et
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(Object obj) {
        boolean z5;
        char c6;
        V0.b bVar;
        boolean isAvailable;
        boolean isEnabled;
        C0863kG c0863kG = this.f11038k;
        A0 a02 = (A0) obj;
        synchronized (c0863kG.f12784c) {
            try {
                z5 = true;
                if (c0863kG.f12786f.f12010o && !c0863kG.e && a02.f7143z > 2) {
                    String str = a02.f7130m;
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -2123537834:
                                if (str.equals("audio/eac3-joc")) {
                                    c6 = 2;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 187078296:
                                if (str.equals("audio/ac3")) {
                                    c6 = 0;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 187078297:
                                if (str.equals("audio/ac4")) {
                                    c6 = 3;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            case 1504578661:
                                if (str.equals("audio/eac3")) {
                                    c6 = 1;
                                    break;
                                }
                                c6 = 65535;
                                break;
                            default:
                                c6 = 65535;
                                break;
                        }
                        if (c6 != 0) {
                            if (c6 != 1) {
                                if (c6 != 2) {
                                }
                            }
                        }
                        if (AbstractC1230sp.f14158a >= 32) {
                            V0.b bVar2 = c0863kG.g;
                            if (bVar2 != null) {
                                if (!bVar2.f3636k) {
                                }
                            }
                        }
                    }
                    if (AbstractC1230sp.f14158a >= 32 && (bVar = c0863kG.g) != null && bVar.f3636k) {
                        isAvailable = ((Spatializer) bVar.f3637l).isAvailable();
                        if (isAvailable) {
                            isEnabled = ((Spatializer) c0863kG.g.f3637l).isEnabled();
                            if (isEnabled && c0863kG.g.j(a02, c0863kG.f12787h)) {
                            }
                        }
                    }
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }
}
