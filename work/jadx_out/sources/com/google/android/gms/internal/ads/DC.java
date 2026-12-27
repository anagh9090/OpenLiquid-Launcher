package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class DC implements InterfaceC1474yC {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7610c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final List f7611a;

    /* renamed from: b, reason: collision with root package name */
    public final List f7612b;

    static {
        C1518zC.a(Collections.EMPTY_SET);
    }

    public /* synthetic */ DC(List list, List list2) {
        this.f7611a = list;
        this.f7612b = list2;
    }

    public static C1064oy a(int i6, int i7) {
        return new C1064oy(i6, i7);
    }

    @Override // com.google.android.gms.internal.ads.CC
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set e() {
        int i6;
        List list = this.f7611a;
        int size = list.size();
        List list2 = this.f7612b;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            Collection collection = (Collection) ((CC) list2.get(i7)).e();
            size += collection.size();
            arrayList.add(collection);
        }
        if (size < 3) {
            i6 = size + 1;
        } else if (size < 1073741824) {
            i6 = (int) ((size / 0.75f) + 1.0f);
        } else {
            i6 = Integer.MAX_VALUE;
        }
        HashSet hashSet = new HashSet(i6);
        int size3 = list.size();
        for (int i8 = 0; i8 < size3; i8++) {
            Object e = ((CC) list.get(i8)).e();
            e.getClass();
            hashSet.add(e);
        }
        int size4 = arrayList.size();
        for (int i9 = 0; i9 < size4; i9++) {
            for (Object obj : (Collection) arrayList.get(i9)) {
                obj.getClass();
                hashSet.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
