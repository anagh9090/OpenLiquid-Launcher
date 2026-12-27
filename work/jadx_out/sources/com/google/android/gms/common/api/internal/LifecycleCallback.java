package com.google.android.gms.common.api.internal;

import V1.D;
import V1.e;
import V1.f;
import W1.w;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.fragment.app.B;
import androidx.fragment.app.C0184a;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class LifecycleCallback {

    /* renamed from: k, reason: collision with root package name */
    public final Object f7104k;

    public LifecycleCallback(f fVar) {
        this.f7104k = fVar;
    }

    public static f b(FragmentActivity fragmentActivity) {
        D d6;
        w.f(fragmentActivity, "Activity must not be null");
        WeakHashMap weakHashMap = D.f0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (d6 = (D) weakReference.get()) != null) {
            return d6;
        }
        try {
            D d7 = (D) fragmentActivity.B().w("SupportLifecycleFragmentImpl");
            if (d7 == null || d7.f6209w) {
                d7 = new D();
                B B5 = fragmentActivity.B();
                B5.getClass();
                C0184a c0184a = new C0184a(B5);
                c0184a.e(0, d7, "SupportLifecycleFragmentImpl", 1);
                c0184a.d(true);
            }
            weakHashMap.put(fragmentActivity, new WeakReference(d7));
            return d7;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Keep
    private static f getChimeraLifecycleFragmentImpl(e eVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V1.f, java.lang.Object] */
    public final Activity a() {
        Activity d6 = this.f7104k.d();
        w.e(d6);
        return d6;
    }

    public void c(int i6, int i7, Intent intent) {
    }

    public void d(Bundle bundle) {
    }

    public void e() {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }
}
