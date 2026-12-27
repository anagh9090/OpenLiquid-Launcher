package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.gms.internal.ads.qm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1140qm {

    /* renamed from: a, reason: collision with root package name */
    public final C1537zo f13878a;

    /* renamed from: b, reason: collision with root package name */
    public final C0530cp f13879b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0440am f13880c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f13881d;
    public final ArrayDeque e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f13882f;
    public final Object g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13883h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f13884i;

    public C1140qm(Looper looper, C1537zo c1537zo, InterfaceC0440am interfaceC0440am) {
        this(new CopyOnWriteArraySet(), looper, c1537zo, interfaceC0440am, true);
    }

    public final void a(Object obj) {
        synchronized (this.g) {
            try {
                if (this.f13883h) {
                    return;
                }
                this.f13881d.add(new C0658fm(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        e();
        ArrayDeque arrayDeque = this.f13882f;
        if (!arrayDeque.isEmpty()) {
            C0530cp c0530cp = this.f13879b;
            if (!c0530cp.f11659a.hasMessages(0)) {
                c0530cp.getClass();
                Ro e = C0530cp.e();
                Handler handler = c0530cp.f11659a;
                Message obtainMessage = handler.obtainMessage(0);
                e.f10020a = obtainMessage;
                obtainMessage.getClass();
                handler.sendMessageAtFrontOfQueue(obtainMessage);
                e.f10020a = null;
                C0530cp.d(e);
            }
            ArrayDeque arrayDeque2 = this.e;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque2.addAll(arrayDeque);
            arrayDeque.clear();
            if (isEmpty) {
                while (!arrayDeque2.isEmpty()) {
                    ((Runnable) arrayDeque2.peekFirst()).run();
                    arrayDeque2.removeFirst();
                }
            }
        }
    }

    public final void c(int i6, Ul ul) {
        e();
        this.f13882f.add(new Jl(new CopyOnWriteArraySet(this.f13881d), i6, ul));
    }

    public final void d() {
        e();
        synchronized (this.g) {
            this.f13883h = true;
        }
        Iterator it = this.f13881d.iterator();
        while (it.hasNext()) {
            C0658fm c0658fm = (C0658fm) it.next();
            InterfaceC0440am interfaceC0440am = this.f13880c;
            c0658fm.f12166d = true;
            if (c0658fm.f12165c) {
                c0658fm.f12165c = false;
                interfaceC0440am.e(c0658fm.f12163a, c0658fm.f12164b.e());
            }
        }
        this.f13881d.clear();
    }

    public final void e() {
        boolean z5;
        if (!this.f13884i) {
            return;
        }
        if (Thread.currentThread() == this.f13879b.f11659a.getLooper().getThread()) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
    }

    public C1140qm(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, C1537zo c1537zo, InterfaceC0440am interfaceC0440am, boolean z5) {
        this.f13878a = c1537zo;
        this.f13881d = copyOnWriteArraySet;
        this.f13880c = interfaceC0440am;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f13882f = new ArrayDeque();
        this.f13879b = c1537zo.a(looper, new Handler.Callback() { // from class: com.google.android.gms.internal.ads.yl
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                C1140qm c1140qm = C1140qm.this;
                Iterator it = c1140qm.f13881d.iterator();
                while (it.hasNext()) {
                    C0658fm c0658fm = (C0658fm) it.next();
                    if (!c0658fm.f12166d && c0658fm.f12165c) {
                        r e = c0658fm.f12164b.e();
                        c0658fm.f12164b = new M.f(4);
                        c0658fm.f12165c = false;
                        c1140qm.f13880c.e(c0658fm.f12163a, e);
                    }
                    if (c1140qm.f13879b.f11659a.hasMessages(0)) {
                        return true;
                    }
                }
                return true;
            }
        });
        this.f13884i = z5;
    }
}
