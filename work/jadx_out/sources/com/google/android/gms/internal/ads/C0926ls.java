package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ls, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0926ls {
    public static final C0926ls g = new C0926ls();

    /* renamed from: h, reason: collision with root package name */
    public static final Handler f13032h = new Handler(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public static Handler f13033i = null;

    /* renamed from: j, reason: collision with root package name */
    public static final A4 f13034j = new A4(6);

    /* renamed from: k, reason: collision with root package name */
    public static final A4 f13035k = new A4(7);

    /* renamed from: f, reason: collision with root package name */
    public long f13040f;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13036a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13037b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final W4.d f13039d = new W4.d();

    /* renamed from: c, reason: collision with root package name */
    public final C0620es f13038c = new C0620es(0);
    public final C1049oj e = new C1049oj(new Qq(29));

    public static void b() {
        if (f13033i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f13033i = handler;
            handler.post(f13034j);
            f13033i.postDelayed(f13035k, 200L);
        }
    }

    public final void a(View view, Cl cl, JSONObject jSONObject, boolean z5) {
        char c6;
        Object obj;
        boolean z6;
        boolean z7;
        int i6;
        if (L.i(view) == null) {
            W4.d dVar = this.f13039d;
            boolean z8 = true;
            if (((HashSet) dVar.f3954o).contains(view)) {
                c6 = 1;
            } else if (dVar.f3950k) {
                c6 = 2;
            } else {
                c6 = 3;
            }
            if (c6 != 3) {
                JSONObject e = cl.e(view);
                AbstractC0838js.b(jSONObject, e);
                HashMap hashMap = (HashMap) dVar.f3951l;
                if (hashMap.size() == 0) {
                    obj = null;
                } else {
                    Object obj2 = (String) hashMap.get(view);
                    if (obj2 != null) {
                        hashMap.remove(view);
                    }
                    obj = obj2;
                }
                boolean z9 = false;
                if (obj != null) {
                    try {
                        e.put("adSessionId", obj);
                    } catch (JSONException unused) {
                    }
                    WeakHashMap weakHashMap = (WeakHashMap) dVar.f3958s;
                    if (weakHashMap.containsKey(view)) {
                        weakHashMap.put(view, Boolean.TRUE);
                    } else {
                        z9 = true;
                    }
                    try {
                        e.put("hasWindowFocus", Boolean.valueOf(z9));
                    } catch (JSONException unused2) {
                    }
                    dVar.f3950k = true;
                    return;
                }
                HashMap hashMap2 = (HashMap) dVar.f3952m;
                C0882ks c0882ks = (C0882ks) hashMap2.get(view);
                if (c0882ks != null) {
                    hashMap2.remove(view);
                }
                if (c0882ks != null) {
                    C0446as c0446as = c0882ks.f12845a;
                    JSONArray jSONArray = new JSONArray();
                    ArrayList arrayList = c0882ks.f12846b;
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        jSONArray.put((String) arrayList.get(i7));
                    }
                    try {
                        e.put("isFriendlyObstructionFor", jSONArray);
                        e.put("friendlyObstructionClass", c0446as.f11367b);
                        e.put("friendlyObstructionPurpose", c0446as.f11368c);
                        e.put("friendlyObstructionReason", c0446as.f11369d);
                    } catch (JSONException unused3) {
                    }
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z5 || z6) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c6 != 1) {
                    z8 = false;
                }
                cl.getClass();
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (z8) {
                        HashMap hashMap3 = new HashMap();
                        for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                            View childAt = viewGroup.getChildAt(i8);
                            ArrayList arrayList2 = (ArrayList) hashMap3.get(Float.valueOf(childAt.getZ()));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                hashMap3.put(Float.valueOf(childAt.getZ()), arrayList2);
                            }
                            arrayList2.add(childAt);
                        }
                        ArrayList arrayList3 = new ArrayList(hashMap3.keySet());
                        Collections.sort(arrayList3);
                        int size2 = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            ArrayList arrayList4 = (ArrayList) hashMap3.get((Float) arrayList3.get(i9));
                            int size3 = arrayList4.size();
                            int i10 = 0;
                            while (true) {
                                i6 = i9 + 1;
                                if (i10 < size3) {
                                    a((View) arrayList4.get(i10), cl, e, z7);
                                    i10++;
                                }
                            }
                            i9 = i6;
                        }
                        return;
                    }
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        a(viewGroup.getChildAt(i11), cl, e, z7);
                    }
                }
            }
        }
    }
}
