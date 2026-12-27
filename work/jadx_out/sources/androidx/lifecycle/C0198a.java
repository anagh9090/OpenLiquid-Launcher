package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0198a {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6273a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6274b;

    public C0198a(HashMap hashMap) {
        this.f6274b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC0209l enumC0209l = (EnumC0209l) entry.getValue();
            List list = (List) this.f6273a.get(enumC0209l);
            if (list == null) {
                list = new ArrayList();
                this.f6273a.put(enumC0209l, list);
            }
            list.add((C0199b) entry.getKey());
        }
    }

    public static void a(List list, r rVar, EnumC0209l enumC0209l, q qVar) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0199b c0199b = (C0199b) list.get(size);
                c0199b.getClass();
                try {
                    int i6 = c0199b.f6275a;
                    Method method = c0199b.f6276b;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                method.invoke(qVar, rVar, enumC0209l);
                            }
                        } else {
                            method.invoke(qVar, rVar);
                        }
                    } else {
                        method.invoke(qVar, null);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to call observer method", e4.getCause());
                }
            }
        }
    }
}
