package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.q7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1118q7 implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13771k;

    public /* synthetic */ CallableC1118q7(int i6) {
        this.f13771k = i6;
    }

    private final Object a() {
        String str;
        A1.r rVar = A1.r.f67A;
        B1.E0 e02 = rVar.f78m;
        synchronized (e02.f309a) {
            str = (String) e02.e;
        }
        return new C0443ap(1, str, rVar.f78m.k());
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String z5;
        String A5;
        String str;
        switch (this.f13771k) {
            case 0:
                return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
            case 1:
                A1.r rVar = A1.r.f67A;
                rVar.f75j.getClass();
                return new C1011np(System.currentTimeMillis() - rVar.g.d().y().f14100f);
            case 2:
                A1.r rVar2 = A1.r.f67A;
                com.google.android.gms.ads.internal.util.J j6 = rVar2.f70c;
                N5 x2 = rVar2.g.d().x();
                Bundle bundle = null;
                if (x2 != null && (!rVar2.g.d().o() || !rVar2.g.d().p())) {
                    if (x2.f9424l) {
                        synchronized (x2.f9425m) {
                            x2.f9424l = false;
                            x2.f9425m.notifyAll();
                            E1.k.d("ContentFetchThread: wakeup");
                        }
                    }
                    J5 a6 = x2.a();
                    if (a6 != null) {
                        z5 = a6.f8845o;
                        str = a6.f8846p;
                        A5 = a6.f8847q;
                        if (z5 != null) {
                            rVar2.g.d().I(z5);
                        }
                        if (A5 != null) {
                            rVar2.g.d().J(A5);
                        }
                    } else {
                        z5 = rVar2.g.d().z();
                        A5 = rVar2.g.d().A();
                        str = null;
                    }
                    Bundle bundle2 = new Bundle(1);
                    if (!rVar2.g.d().p()) {
                        if (A5 != null && !TextUtils.isEmpty(A5)) {
                            bundle2.putString("v_fp_vertical", A5);
                        } else {
                            bundle2.putString("v_fp_vertical", "no_hash");
                        }
                    }
                    if (z5 != null && !rVar2.g.d().o()) {
                        bundle2.putString("fingerprint", z5);
                        if (!z5.equals(str)) {
                            bundle2.putString("v_fp", str);
                        }
                    }
                    if (!bundle2.isEmpty()) {
                        bundle = bundle2;
                    }
                }
                return new Xo(1, bundle);
            case 3:
                return a();
            case 4:
                Bundle bundle3 = new Bundle();
                Runtime runtime = Runtime.getRuntime();
                bundle3.putLong("runtime_free", runtime.freeMemory());
                bundle3.putLong("runtime_max", runtime.maxMemory());
                bundle3.putLong("runtime_total", runtime.totalMemory());
                bundle3.putInt("web_view_count", A1.r.f67A.g.f15161j.get());
                return new Xo(2, bundle3);
            case 5:
                return new C0835jp(2, new JSONObject());
            case 6:
                HashMap hashMap = new HashMap();
                C1161r7 c1161r7 = AbstractC1293u7.f14427D;
                B1.r rVar3 = B1.r.f441d;
                String str2 = (String) rVar3.f444c.a(c1161r7);
                if (str2 != null && !str2.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) rVar3.f444c.a(AbstractC1293u7.f14433E)).intValue()) {
                        for (String str3 : str2.split(",", -1)) {
                            hashMap.put(str3, com.google.android.gms.ads.internal.util.C.a(str3));
                        }
                    }
                }
                return new C0835jp(4, hashMap);
            default:
                return null;
        }
    }
}
