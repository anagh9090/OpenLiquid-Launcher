package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class Wk {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f10849a = new HashMap();

    public final synchronized Vk a(String str) {
        return (Vk) this.f10849a.get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void b(String str, Rq rq) {
        C0909lb l2;
        if (this.f10849a.containsKey(str)) {
            return;
        }
        C0909lb c0909lb = null;
        if (rq != null) {
            try {
                l2 = rq.f10023a.l();
                if (rq != null) {
                    try {
                        c0909lb = rq.f10023a.o();
                    } catch (Throwable th) {
                        try {
                            throw new Exception(th);
                        } catch (Kq unused) {
                        }
                    }
                }
                boolean z5 = true;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.v8)).booleanValue()) {
                    if (rq != null) {
                        try {
                            rq.a();
                        } catch (Kq unused2) {
                        }
                    }
                    z5 = false;
                }
                this.f10849a.put(str, new Vk(str, l2, c0909lb, z5));
            } catch (Throwable th2) {
                try {
                    throw new Exception(th2);
                } catch (Kq unused3) {
                }
            }
        }
        l2 = null;
        if (rq != null) {
        }
        boolean z52 = true;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.v8)).booleanValue()) {
        }
        this.f10849a.put(str, new Vk(str, l2, c0909lb, z52));
    }
}
