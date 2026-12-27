package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class A4 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7153k;

    public /* synthetic */ A4(int i6) {
        this.f7153k = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CountDownLatch countDownLatch;
        boolean z5;
        Throwable th;
        Iterator it;
        View view;
        Iterator it2;
        Boolean bool;
        String str;
        String i6;
        switch (this.f7153k) {
            case 0:
                try {
                    B4.f7291b = MessageDigest.getInstance("MD5");
                    countDownLatch = B4.e;
                } catch (NoSuchAlgorithmException unused) {
                    countDownLatch = B4.e;
                } catch (Throwable th2) {
                    B4.e.countDown();
                    throw th2;
                }
                countDownLatch.countDown();
                return;
            case 1:
                L.u("Pinged SB successfully.");
                return;
            case 2:
                Looper.myLooper().quit();
                return;
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                C0926ls c0926ls = C0926ls.g;
                c0926ls.getClass();
                c0926ls.f13037b.clear();
                for (Pr pr : Collections.unmodifiableCollection(Xr.f10972c.f10974b)) {
                }
                c0926ls.f13040f = System.nanoTime();
                W4.d dVar = c0926ls.f13039d;
                dVar.getClass();
                Xr xr = Xr.f10972c;
                HashMap hashMap = (HashMap) dVar.f3952m;
                HashMap hashMap2 = (HashMap) dVar.f3951l;
                HashSet hashSet = (HashSet) dVar.f3954o;
                HashMap hashMap3 = (HashMap) dVar.f3953n;
                HashMap hashMap4 = (HashMap) dVar.f3957r;
                HashSet hashSet2 = (HashSet) dVar.f3955p;
                HashSet hashSet3 = (HashSet) dVar.f3956q;
                if (xr != null) {
                    Iterator it3 = Collections.unmodifiableCollection(xr.f10974b).iterator();
                    while (it3.hasNext()) {
                        Pr pr2 = (Pr) it3.next();
                        View view2 = (View) pr2.f9788c.get();
                        if (pr2.e && !pr2.f9790f) {
                            String str2 = pr2.g;
                            if (view2 != null) {
                                if (!view2.isAttachedToWindow()) {
                                    i6 = "notAttached";
                                } else {
                                    boolean hasWindowFocus = view2.hasWindowFocus();
                                    WeakHashMap weakHashMap = (WeakHashMap) dVar.f3958s;
                                    if (hasWindowFocus) {
                                        weakHashMap.remove(view2);
                                        bool = Boolean.FALSE;
                                    } else if (weakHashMap.containsKey(view2)) {
                                        bool = (Boolean) weakHashMap.get(view2);
                                    } else {
                                        Boolean bool2 = Boolean.FALSE;
                                        weakHashMap.put(view2, bool2);
                                        bool = bool2;
                                    }
                                    if (bool.booleanValue()) {
                                        it2 = it3;
                                        str = "noWindowFocus";
                                    } else {
                                        HashSet hashSet4 = new HashSet();
                                        View view3 = view2;
                                        while (view3 != null) {
                                            i6 = L.i(view3);
                                            if (i6 == null) {
                                                hashSet4.add(view3);
                                                Object parent = view3.getParent();
                                                Iterator it4 = it3;
                                                if (parent instanceof View) {
                                                    view3 = (View) parent;
                                                    it3 = it4;
                                                } else {
                                                    it3 = it4;
                                                    view3 = null;
                                                }
                                            }
                                        }
                                        it2 = it3;
                                        hashSet.addAll(hashSet4);
                                        str = null;
                                    }
                                    if (str != null) {
                                        hashSet2.add(str2);
                                        hashMap2.put(view2, str2);
                                        ArrayList arrayList = pr2.f9787b.f11526a;
                                        int size = arrayList.size();
                                        int i7 = 0;
                                        while (i7 < size) {
                                            Object obj = arrayList.get(i7);
                                            i7++;
                                            C0446as c0446as = (C0446as) obj;
                                            View view4 = (View) c0446as.f11366a.get();
                                            if (view4 != null) {
                                                C0882ks c0882ks = (C0882ks) hashMap.get(view4);
                                                if (c0882ks != null) {
                                                    c0882ks.f12846b.add(str2);
                                                } else {
                                                    hashMap.put(view4, new C0882ks(c0446as, str2));
                                                }
                                            }
                                        }
                                    } else if (str != "noWindowFocus") {
                                        hashSet3.add(str2);
                                        hashMap3.put(str2, view2);
                                        hashMap4.put(str2, str);
                                    }
                                }
                                str = i6;
                                it2 = it3;
                                if (str != null) {
                                }
                            } else {
                                hashSet3.add(str2);
                                hashMap4.put(str2, "noAdView");
                            }
                        } else {
                            it2 = it3;
                        }
                        it3 = it2;
                    }
                }
                long nanoTime = System.nanoTime();
                C0620es c0620es = c0926ls.f13038c;
                Yi yi = (Yi) c0620es.f12062l;
                int size2 = hashSet3.size();
                C1049oj c1049oj = c0926ls.e;
                if (size2 > 0) {
                    Iterator it5 = hashSet3.iterator();
                    while (it5.hasNext()) {
                        String str3 = (String) it5.next();
                        JSONObject O5 = yi.O(null);
                        View view5 = (View) hashMap3.get(str3);
                        HashMap hashMap5 = hashMap;
                        String str4 = (String) hashMap4.get(str3);
                        HashMap hashMap6 = hashMap2;
                        if (str4 != null) {
                            JSONObject e = ((Cl) c0620es.f12061k).e(view5);
                            try {
                                e.put("adSessionId", str3);
                            } catch (JSONException unused2) {
                            }
                            try {
                                e.put("notVisibleReason", str4);
                            } catch (JSONException unused3) {
                            }
                            AbstractC0838js.b(O5, e);
                        }
                        AbstractC0838js.d(O5);
                        HashSet hashSet5 = new HashSet();
                        hashSet5.add(str3);
                        c1049oj.getClass();
                        AsyncTaskC1058os asyncTaskC1058os = new AsyncTaskC1058os(c1049oj, hashSet5, O5, nanoTime, 0);
                        Qq qq = (Qq) c1049oj.f13420m;
                        asyncTaskC1058os.f13171a = qq;
                        ArrayDeque arrayDeque = (ArrayDeque) qq.f9901m;
                        arrayDeque.add(asyncTaskC1058os);
                        if (((AbstractAsyncTaskC0970ms) qq.f9902n) == null) {
                            AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms = (AbstractAsyncTaskC0970ms) arrayDeque.poll();
                            qq.f9902n = abstractAsyncTaskC0970ms;
                            if (abstractAsyncTaskC0970ms != null) {
                                abstractAsyncTaskC0970ms.executeOnExecutor((ThreadPoolExecutor) qq.f9900l, new Object[0]);
                                hashMap = hashMap5;
                                hashMap2 = hashMap6;
                            }
                        }
                        hashMap = hashMap5;
                        hashMap2 = hashMap6;
                    }
                }
                HashMap hashMap7 = hashMap;
                HashMap hashMap8 = hashMap2;
                if (hashSet2.size() > 0) {
                    JSONObject O6 = yi.O(null);
                    yi.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    Xr xr2 = Xr.f10972c;
                    if (xr2 != null) {
                        Collection unmodifiableCollection = Collections.unmodifiableCollection(xr2.f10974b);
                        int size3 = unmodifiableCollection.size();
                        IdentityHashMap identityHashMap = new IdentityHashMap(size3 + size3 + 3);
                        Iterator it6 = unmodifiableCollection.iterator();
                        while (it6.hasNext()) {
                            View view6 = (View) ((Pr) it6.next()).f9788c.get();
                            if (view6 != null && view6.isAttachedToWindow() && view6.isShown()) {
                                View view7 = view6;
                                while (true) {
                                    if (view7 != null) {
                                        if (view7.getAlpha() != 0.0f) {
                                            Object parent2 = view7.getParent();
                                            if (parent2 instanceof View) {
                                                view = (View) parent2;
                                            } else {
                                                view = null;
                                            }
                                            view7 = view;
                                        }
                                    } else {
                                        View rootView = view6.getRootView();
                                        if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                            identityHashMap.put(rootView, rootView);
                                            float z6 = rootView.getZ();
                                            int size4 = arrayList2.size();
                                            while (true) {
                                                if (size4 > 0) {
                                                    it = it6;
                                                    int i8 = size4 - 1;
                                                    if (((View) arrayList2.get(i8)).getZ() > z6) {
                                                        size4 = i8;
                                                        it6 = it;
                                                    }
                                                } else {
                                                    it = it6;
                                                }
                                            }
                                            arrayList2.add(size4, rootView);
                                            it6 = it;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    int size5 = arrayList2.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        c0926ls.a((View) arrayList2.get(i9), (Cl) yi.f11062l, O6, false);
                    }
                    AbstractC0838js.d(O6);
                    c1049oj.getClass();
                    z5 = false;
                    th = null;
                    AsyncTaskC1058os asyncTaskC1058os2 = new AsyncTaskC1058os(c1049oj, hashSet2, O6, nanoTime, 1);
                    Qq qq2 = (Qq) c1049oj.f13420m;
                    asyncTaskC1058os2.f13171a = qq2;
                    ArrayDeque arrayDeque2 = (ArrayDeque) qq2.f9901m;
                    arrayDeque2.add(asyncTaskC1058os2);
                    if (((AbstractAsyncTaskC0970ms) qq2.f9902n) == null) {
                        AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms2 = (AbstractAsyncTaskC0970ms) arrayDeque2.poll();
                        qq2.f9902n = abstractAsyncTaskC0970ms2;
                        if (abstractAsyncTaskC0970ms2 != null) {
                            abstractAsyncTaskC0970ms2.executeOnExecutor((ThreadPoolExecutor) qq2.f9900l, new Object[0]);
                        }
                    }
                } else {
                    z5 = false;
                    th = null;
                    c1049oj.getClass();
                    AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms3 = new AbstractAsyncTaskC0970ms(c1049oj);
                    Qq qq3 = (Qq) c1049oj.f13420m;
                    abstractAsyncTaskC0970ms3.f13171a = qq3;
                    ArrayDeque arrayDeque3 = (ArrayDeque) qq3.f9901m;
                    arrayDeque3.add(abstractAsyncTaskC0970ms3);
                    if (((AbstractAsyncTaskC0970ms) qq3.f9902n) == null) {
                        AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms4 = (AbstractAsyncTaskC0970ms) arrayDeque3.poll();
                        qq3.f9902n = abstractAsyncTaskC0970ms4;
                        if (abstractAsyncTaskC0970ms4 != null) {
                            abstractAsyncTaskC0970ms4.executeOnExecutor((ThreadPoolExecutor) qq3.f9900l, new Object[0]);
                        }
                    }
                }
                hashMap8.clear();
                hashMap7.clear();
                hashMap3.clear();
                hashSet.clear();
                hashSet2.clear();
                hashSet3.clear();
                hashMap4.clear();
                dVar.f3950k = z5;
                long nanoTime2 = System.nanoTime() - c0926ls.f13040f;
                ArrayList arrayList3 = c0926ls.f13036a;
                if (arrayList3.size() > 0) {
                    Iterator it7 = arrayList3.iterator();
                    if (it7.hasNext()) {
                        if (it7.next() == null) {
                            TimeUnit.NANOSECONDS.toMillis(nanoTime2);
                            throw th;
                        }
                        throw new ClassCastException();
                    }
                    return;
                }
                return;
            case 7:
                Handler handler = C0926ls.f13033i;
                if (handler != null) {
                    handler.post(C0926ls.f13034j);
                    C0926ls.f13033i.postDelayed(C0926ls.f13035k, 200L);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
