package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.s9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1207s9 implements D1.n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14070a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f14071b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0005a f14072c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f14073d;
    public final /* synthetic */ Map e;

    public C1207s9(boolean z5, InterfaceC0005a interfaceC0005a, HashMap hashMap, Map map) {
        this.f14071b = z5;
        this.f14072c = interfaceC0005a;
        this.f14073d = hashMap;
        this.e = map;
    }

    @Override // D1.n
    public final void v(int i6) {
    }

    @Override // D1.n
    public final void w(boolean z5) {
        if (!this.f14070a) {
            InterfaceC0005a interfaceC0005a = this.f14072c;
            if (z5 && this.f14071b) {
                ((Ri) interfaceC0005a).j0();
            }
            this.f14070a = true;
            String str = (String) this.e.get("event_id");
            Boolean valueOf = Boolean.valueOf(z5);
            HashMap hashMap = this.f14073d;
            hashMap.put(str, valueOf);
            ((R9) interfaceC0005a).a("openIntentAsync", hashMap);
        }
    }
}
