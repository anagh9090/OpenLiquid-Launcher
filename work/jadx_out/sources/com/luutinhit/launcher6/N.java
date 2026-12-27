package com.luutinhit.launcher6;

import android.view.View;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class N implements Comparator {

    /* renamed from: k, reason: collision with root package name */
    public int f17184k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f17185l;

    public N(O o5) {
        this.f17185l = o5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        O o5 = this.f17185l;
        I i11 = (I) o5.f17191b.f17077a.get((View) obj);
        I i12 = (I) o5.f17191b.f17077a.get((View) obj2);
        int i13 = this.f17184k;
        if (i13 != 0) {
            if (i13 != 1) {
                if (i13 != 2) {
                    i9 = i11.f17050b;
                    i10 = i12.f17050b;
                } else {
                    i9 = i11.f17049a;
                    i10 = i12.f17049a;
                }
                return i9 - i10;
            }
            i6 = i12.f17050b + i12.f17052d;
            i7 = i11.f17050b;
            i8 = i11.f17052d;
        } else {
            i6 = i12.f17049a + i12.f17051c;
            i7 = i11.f17049a;
            i8 = i11.f17051c;
        }
        return i6 - (i7 + i8);
    }
}
