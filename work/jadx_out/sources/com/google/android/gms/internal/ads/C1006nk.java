package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.nk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1006nk implements E5 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13287k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0306Ie f13288l;

    public /* synthetic */ C1006nk(InterfaceC0306Ie interfaceC0306Ie, int i6) {
        this.f13287k = i6;
        this.f13288l = interfaceC0306Ie;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        String str;
        switch (this.f13287k) {
            case 0:
                C0390We J2 = this.f13288l.J();
                Rect rect = d52.f7597d;
                J2.r0(rect.left, rect.top);
                return;
            case 1:
                HashMap hashMap = new HashMap();
                if (true != d52.f7601j) {
                    str = "0";
                } else {
                    str = "1";
                }
                hashMap.put("isVisible", str);
                this.f13288l.a("onAdVisibilityChanged", hashMap);
                return;
            default:
                C0390We c0390We = ((C0354Qe) this.f13288l).f9850k.f10198x;
                Rect rect2 = d52.f7597d;
                c0390We.r0(rect2.left, rect2.top);
                return;
        }
    }
}
