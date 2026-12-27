package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* renamed from: com.google.android.gms.internal.ads.cr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0532cr implements InterfaceC0489br {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f11664a;

    public C0532cr(B1.V0 v02, String str, int i6, String str2, B1.b1 b1Var) {
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i6));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(v02.f347l));
        }
        if (hashSet.contains("extras")) {
            arrayList.add(a(v02.f348m));
        } else if (hashSet.contains("npa")) {
            arrayList.add(v02.f348m.getString("npa"));
        }
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(v02.f349n));
        }
        if (hashSet.contains("keywords")) {
            List list = v02.f350o;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(v02.f351p));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(v02.f352q));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(v02.f353r));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(v02.f354s);
        }
        if (hashSet.contains("location")) {
            Location location = v02.f356u;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(v02.f357v);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(a(v02.f358w));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(a(v02.f359x));
        }
        if (hashSet.contains("categoryExclusions")) {
            List list2 = v02.f360y;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(v02.f361z);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(v02.f336A);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(v02.f337B));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(v02.f339D));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(v02.f340E);
        }
        if (hashSet.contains("orientation")) {
            if (b1Var != null) {
                arrayList.add(Integer.valueOf(b1Var.f392k));
            } else {
                arrayList.add(null);
            }
        }
        this.f11664a = arrayList.toArray();
    }

    public static String a(Bundle bundle) {
        String obj;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj2 = bundle.get((String) it.next());
            if (obj2 == null) {
                obj = "null";
            } else if (obj2 instanceof Bundle) {
                obj = a((Bundle) obj2);
            } else {
                obj = obj2.toString();
            }
            sb.append(obj);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0532cr)) {
            return false;
        }
        return Arrays.equals(this.f11664a, ((C0532cr) obj).f11664a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11664a);
    }

    public final String toString() {
        Object[] objArr = this.f11664a;
        return "[PoolKey#" + Arrays.hashCode(objArr) + " " + Arrays.toString(objArr) + "]";
    }
}
