package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class Qj implements GestureDetector.OnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final Cj f9856a;

    /* renamed from: b, reason: collision with root package name */
    public final Nj f9857b;

    public Qj(Cj cj, Nj nj) {
        this.f9856a = cj;
        this.f9857b = nj;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0001, B:9:0x0008, B:13:0x001c, B:14:0x0068, B:16:0x0070, B:22:0x0031, B:26:0x0046, B:29:0x005a), top: B:2:0x0001 }] */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        int y5;
        try {
            if (this.f9856a != null) {
                int i6 = -1;
                if (Math.abs(f6) > Math.abs(f7)) {
                    if (f6 > 0.0f) {
                        y5 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f6) * 1000.0f);
                        i6 = 1;
                    } else {
                        if (f6 < 0.0f) {
                            y5 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f6) * 1000.0f);
                            i6 = 2;
                        }
                        y5 = 0;
                    }
                    if (i6 == this.f9856a.q()) {
                        this.f9856a.d(y5, this.f9857b.f9472n);
                        return false;
                    }
                } else {
                    if (f7 > 0.0f) {
                        y5 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f7) * 1000.0f);
                        i6 = 8;
                    } else {
                        if (f7 < 0.0f) {
                            y5 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f7) * 1000.0f);
                            i6 = 4;
                        }
                        y5 = 0;
                    }
                    if (i6 == this.f9856a.q()) {
                    }
                }
            }
            return false;
        } finally {
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
