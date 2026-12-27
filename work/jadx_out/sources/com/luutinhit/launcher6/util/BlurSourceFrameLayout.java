package com.luutinhit.launcher6.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import w3.C2189k;
import w3.InterfaceC2190l;

/* loaded from: classes.dex */
public class BlurSourceFrameLayout extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public final C2189k f19206k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f19207l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f19208m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f19209n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC2190l f19210o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC2190l f19211p;

    public BlurSourceFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19207l = false;
        this.f19208m = false;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f19206k = new C2189k();
            this.f19209n = true;
        } else {
            this.f19206k = null;
            this.f19209n = false;
        }
    }

    public final boolean a() {
        if (!this.f19207l && !this.f19208m) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RecordingCanvas beginRecording;
        boolean a6 = a();
        C2189k c2189k = this.f19206k;
        if (a6 && Build.VERSION.SDK_INT >= 31 && c2189k != null && canvas.isHardwareAccelerated()) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (c2189k.f24794b != width || c2189k.f24795c != height) {
                    c2189k.f24794b = width;
                    c2189k.f24795c = height;
                    c2189k.f24793a.setPosition(0, 0, width, height);
                    c2189k.f24793a.setClipToBounds(false);
                }
                beginRecording = c2189k.f24793a.beginRecording(width, height);
                try {
                    super.dispatchDraw(beginRecording);
                    c2189k.f24793a.endRecording();
                    c2189k.e = true;
                    c2189k.f24796d++;
                    canvas.drawRenderNode(c2189k.f24793a);
                    return;
                } catch (Throwable th) {
                    c2189k.f24793a.endRecording();
                    throw th;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (!a6 && Build.VERSION.SDK_INT >= 31 && c2189k != null && c2189k.e) {
            c2189k.e = false;
            c2189k.f24793a.discardDisplayList();
        }
    }

    public long getContentGeneration() {
        C2189k c2189k;
        if (Build.VERSION.SDK_INT >= 31 && (c2189k = this.f19206k) != null) {
            return c2189k.f24796d;
        }
        return 0L;
    }

    public RenderNode getContentNode() {
        boolean hasDisplayList;
        C2189k c2189k = this.f19206k;
        if (c2189k != null && c2189k.e) {
            hasDisplayList = c2189k.f24793a.hasDisplayList();
            if (hasDisplayList) {
                return c2189k.f24793a;
            }
            return null;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        ViewParent invalidateChildInParent = super.invalidateChildInParent(iArr, rect);
        if (a()) {
            InterfaceC2190l interfaceC2190l = this.f19210o;
            if (interfaceC2190l != null) {
                interfaceC2190l.a();
            }
            InterfaceC2190l interfaceC2190l2 = this.f19211p;
            if (interfaceC2190l2 != null) {
                interfaceC2190l2.a();
            }
        }
        return invalidateChildInParent;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (a()) {
            InterfaceC2190l interfaceC2190l = this.f19210o;
            if (interfaceC2190l != null) {
                interfaceC2190l.a();
            }
            InterfaceC2190l interfaceC2190l2 = this.f19211p;
            if (interfaceC2190l2 != null) {
                interfaceC2190l2.a();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C2189k c2189k;
        if (Build.VERSION.SDK_INT >= 31 && (c2189k = this.f19206k) != null) {
            c2189k.e = false;
            c2189k.f24793a.discardDisplayList();
        }
        super.onDetachedFromWindow();
    }

    public void setCaptureEnabled(boolean z5) {
        if (this.f19207l != z5) {
            boolean a6 = a();
            this.f19207l = z5;
            if (this.f19209n && a6 != a()) {
                invalidate();
            }
        }
    }

    public void setOnSourceInvalidatedListener(InterfaceC2190l interfaceC2190l) {
        this.f19210o = interfaceC2190l;
    }

    public void setSecondaryCaptureEnabled(boolean z5) {
        if (this.f19208m != z5) {
            boolean a6 = a();
            this.f19208m = z5;
            if (this.f19209n && a6 != a()) {
                invalidate();
            }
        }
    }

    public void setSecondaryInvalidatedListener(InterfaceC2190l interfaceC2190l) {
        this.f19211p = interfaceC2190l;
    }
}
