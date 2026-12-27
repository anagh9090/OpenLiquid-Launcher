package com.luutinhit.launcherios.activity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Callable;

/* renamed from: com.luutinhit.launcherios.activity.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1688k implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20061k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f20062l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f20063m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f20064n;

    public /* synthetic */ CallableC1688k(BaseActivity baseActivity, int i6, ArrayList arrayList, int i7) {
        this.f20061k = i7;
        this.f20064n = baseActivity;
        this.f20062l = i6;
        this.f20063m = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        E3.h hVar;
        String str;
        E3.h hVar2;
        String str2;
        switch (this.f20061k) {
            case 0:
                ArrayList G4 = c2.a.G(((HiddenAppsActivity) this.f20064n).f19759M, this.f20062l);
                if (G4 != null) {
                    HashMap hashMap = new HashMap(G4.size());
                    int size = G4.size();
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = G4.get(i7);
                        i7++;
                        E3.h hVar3 = (E3.h) obj;
                        if (hVar3 != null && (str = hVar3.f1125c) != null) {
                            hashMap.put(str, hVar3);
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = this.f20063m;
                    int size2 = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj2 = arrayList2.get(i8);
                        i8++;
                        String str3 = (String) obj2;
                        if (str3 != null && hashSet.add(str3) && (hVar = (E3.h) hashMap.get(str3)) != null) {
                            arrayList.add(hVar);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(Math.max(0, G4.size() - arrayList.size()));
                    int size3 = G4.size();
                    while (i6 < size3) {
                        Object obj3 = G4.get(i6);
                        i6++;
                        E3.h hVar4 = (E3.h) obj3;
                        if (hVar4 != null && !hashSet.contains(hVar4.f1125c)) {
                            arrayList3.add(hVar4);
                        }
                    }
                    return new C1690m(arrayList3, arrayList);
                }
                throw new IllegalStateException("Failed to load installed apps");
            default:
                ArrayList G5 = c2.a.G(((ProtectAppsActivity) this.f20064n).f19898M, this.f20062l);
                if (G5 != null) {
                    HashMap hashMap2 = new HashMap(G5.size());
                    int size4 = G5.size();
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj4 = G5.get(i10);
                        i10++;
                        E3.h hVar5 = (E3.h) obj4;
                        if (hVar5 != null && (str2 = hVar5.f1125c) != null) {
                            hashMap2.put(str2, hVar5);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList5 = this.f20063m;
                    int size5 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size5) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        String str4 = (String) obj5;
                        if (str4 != null && hashSet2.add(str4) && (hVar2 = (E3.h) hashMap2.get(str4)) != null) {
                            arrayList4.add(hVar2);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(Math.max(0, G5.size() - arrayList4.size()));
                    int size6 = G5.size();
                    while (i9 < size6) {
                        Object obj6 = G5.get(i9);
                        i9++;
                        E3.h hVar6 = (E3.h) obj6;
                        if (hVar6 != null && !hashSet2.contains(hVar6.f1125c)) {
                            arrayList6.add(hVar6);
                        }
                    }
                    return new E(arrayList6, arrayList4);
                }
                throw new IllegalStateException("Failed to load installed apps");
        }
    }
}
