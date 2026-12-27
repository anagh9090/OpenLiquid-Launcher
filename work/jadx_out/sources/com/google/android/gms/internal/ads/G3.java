package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class G3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f8263a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f8264b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f8265c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8266d;
    public final boolean e;

    public G3(int i6, byte[] bArr, Map map, List list, boolean z5) {
        this.f8263a = i6;
        this.f8264b = bArr;
        this.f8265c = map;
        this.f8266d = list == null ? null : Collections.unmodifiableList(list);
        this.e = z5;
    }

    public static List a(Map map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new B3((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public G3(int i6, byte[] bArr, boolean z5, List list) {
        this(i6, bArr, r0, list, z5);
        Map treeMap;
        if (list == null) {
            treeMap = 0;
        } else if (list.isEmpty()) {
            treeMap = Collections.EMPTY_MAP;
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                B3 b32 = (B3) it.next();
                treeMap.put(b32.f7288a, b32.f7289b);
            }
        }
    }
}
