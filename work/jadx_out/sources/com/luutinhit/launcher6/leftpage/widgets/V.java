package com.luutinhit.launcher6.leftpage.widgets;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final String f18794a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18795b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18796c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f18797d;
    public final String e;

    public V(String str, String str2, String str3, ArrayList arrayList, String str4) {
        this.f18794a = "checklist".equals(str) ? "checklist" : "note";
        this.f18795b = str2;
        this.f18796c = str3;
        this.f18797d = arrayList;
        ConcurrentHashMap concurrentHashMap = W.f18798a;
        if (str4 != null) {
            char c6 = 65535;
            switch (str4.hashCode()) {
                case -734239628:
                    if (str4.equals("yellow")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 3027034:
                    if (str4.equals("blue")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 3075958:
                    if (str4.equals("dark")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 3441014:
                    if (str4.equals("pink")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 98436988:
                    if (str4.equals("glass")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 98619139:
                    if (str4.equals("green")) {
                        c6 = 5;
                        break;
                    }
                    break;
            }
            switch (c6) {
            }
            this.e = str4;
        }
        str4 = "yellow";
        this.e = str4;
    }

    public final V a() {
        ArrayList arrayList = this.f18797d;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            U u4 = (U) obj;
            arrayList2.add(new U(u4.f18792a, u4.f18793b));
        }
        return new V(this.f18794a, this.f18795b, this.f18796c, arrayList2, this.e);
    }
}
