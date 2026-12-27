package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class WE implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0426aF f10782k;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Pattern pattern = AbstractC0470bF.f11464a;
        InterfaceC0426aF interfaceC0426aF = this.f10782k;
        return interfaceC0426aF.k(obj2) - interfaceC0426aF.k(obj);
    }
}
