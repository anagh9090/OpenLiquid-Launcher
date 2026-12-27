package com.google.android.gms.ads.internal.util;

import O.S;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.gms.internal.ads.C0515ca;
import com.google.android.gms.internal.ads.ViewTreeObserverOnGlobalLayoutListenerC0299Hd;
import com.google.android.gms.internal.ads.ViewTreeObserverOnGlobalLayoutListenerC0366Se;
import f.AbstractC1735a;
import java.lang.ref.WeakReference;
import m.AbstractC1905b0;
import m.C1943w;
import o.C1976c;
import o.C1979f;
import v0.InterfaceC2165c;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6959a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6960b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6961c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6962d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6963f;

    public D(Activity activity, ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se, ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se2) {
        this.f6963f = activity;
        this.f6962d = viewTreeObserverOnGlobalLayoutListenerC0366Se;
        this.e = viewTreeObserverOnGlobalLayoutListenerC0366Se2;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f6962d;
        Drawable q5 = e2.e.q(compoundButton);
        if (q5 != null) {
            if (this.f6959a || this.f6960b) {
                Drawable mutate = android.support.v4.media.session.i.R(q5).mutate();
                if (this.f6959a) {
                    mutate.setTintList((ColorStateList) this.e);
                }
                if (this.f6960b) {
                    mutate.setTintMode((PorterDuff.Mode) this.f6963f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public void b() {
        C1943w c1943w = (C1943w) this.f6962d;
        Drawable checkMarkDrawable = c1943w.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f6959a || this.f6960b) {
                Drawable mutate = android.support.v4.media.session.i.R(checkMarkDrawable).mutate();
                if (this.f6959a) {
                    mutate.setTintList((ColorStateList) this.e);
                }
                if (this.f6960b) {
                    mutate.setTintMode((PorterDuff.Mode) this.f6963f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(c1943w.getDrawableState());
                }
                c1943w.setCheckMarkDrawable(mutate);
            }
        }
    }

    public Bundle c(String str) {
        if (this.f6960b) {
            Bundle bundle = (Bundle) this.e;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = (Bundle) this.e;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = (Bundle) this.e;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle2;
            }
            this.e = null;
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(AttributeSet attributeSet, int i6) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f6962d;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC1735a.f21339n;
        g2.e E5 = g2.e.E(context, attributeSet, iArr, i6);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        S.o(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) E5.f21498m, i6);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(c2.a.q(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(E5.s(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(AbstractC1905b0.d(typedArray.getInt(3, -1), null));
                }
                E5.G();
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(c2.a.q(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            E5.G();
        } catch (Throwable th) {
            E5.G();
            throw th;
        }
    }

    public void e(String str, InterfaceC2165c interfaceC2165c) {
        Object obj;
        C1979f c1979f = (C1979f) this.f6962d;
        C1976c c6 = c1979f.c(str);
        if (c6 != null) {
            obj = c6.f23237l;
        } else {
            C1976c c1976c = new C1976c(str, interfaceC2165c);
            c1979f.f23246n++;
            C1976c c1976c2 = c1979f.f23244l;
            if (c1976c2 == null) {
                c1979f.f23243k = c1976c;
                c1979f.f23244l = c1976c;
            } else {
                c1976c2.f23238m = c1976c;
                c1976c.f23239n = c1976c2;
                c1979f.f23244l = c1976c;
            }
            obj = null;
        }
        if (((InterfaceC2165c) obj) == null) {
        } else {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void f() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        View decorView;
        if (!this.f6959a) {
            Activity activity = (Activity) this.f6963f;
            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = (ViewTreeObserverOnGlobalLayoutListenerC0366Se) this.e;
            ViewTreeObserver viewTreeObserver3 = null;
            if (activity != null) {
                Window window = activity.getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    viewTreeObserver2 = decorView.getViewTreeObserver();
                } else {
                    viewTreeObserver2 = null;
                }
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0366Se);
                }
            }
            C0515ca c0515ca = A1.r.f67A.f91z;
            ViewTreeObserverOnGlobalLayoutListenerC0299Hd viewTreeObserverOnGlobalLayoutListenerC0299Hd = new ViewTreeObserverOnGlobalLayoutListenerC0299Hd((ViewTreeObserverOnGlobalLayoutListenerC0366Se) this.f6962d, viewTreeObserverOnGlobalLayoutListenerC0366Se);
            View view = (View) ((WeakReference) viewTreeObserverOnGlobalLayoutListenerC0299Hd.f15282k).get();
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                viewTreeObserver3 = viewTreeObserver;
            }
            if (viewTreeObserver3 != null) {
                viewTreeObserverOnGlobalLayoutListenerC0299Hd.i1(viewTreeObserver3);
            }
            this.f6959a = true;
        }
    }

    public /* synthetic */ D(TextView textView) {
        this.e = null;
        this.f6963f = null;
        this.f6959a = false;
        this.f6960b = false;
        this.f6962d = textView;
    }

    public D() {
        this.f6962d = new C1979f();
        this.f6961c = true;
    }
}
