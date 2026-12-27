package com.luutinhit.launcher6;

import android.graphics.Rect;
import java.util.Comparator;

/* renamed from: com.luutinhit.launcher6.p2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1638p2 implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1576g1 f19067k;

    public C1638p2(C1576g1 c1576g1) {
        this.f19067k = c1576g1;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) obj2;
        C1576g1 c1576g1 = this.f19067k;
        int i6 = c1576g1.f18280d;
        int i7 = c1576g1.f18279c * i6;
        long j6 = i7 * 6;
        long j7 = i7;
        long j8 = i6;
        long j9 = (abstractC1584i1.f18362p * j8) + (abstractC1584i1.f18360n * j7) + (abstractC1584i1.f18359m * j6) + abstractC1584i1.f18361o;
        long j10 = (abstractC1584i12.f18362p * j8) + (abstractC1584i12.f18360n * j7) + (abstractC1584i12.f18359m * j6) + abstractC1584i12.f18361o;
        Rect rect = f3.f18250a;
        if (j9 < j10) {
            return -1;
        }
        if (j9 == j10) {
            return 0;
        }
        return 1;
    }
}
