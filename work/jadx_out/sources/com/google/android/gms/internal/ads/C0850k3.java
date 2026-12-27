package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.k3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0850k3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f12750a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12751b;

    /* renamed from: c, reason: collision with root package name */
    public int f12752c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12753d;
    public Object e;

    public C0850k3(int i6, int i7, int i8) {
        String str;
        if (i6 != Integer.MIN_VALUE) {
            str = i6 + "/";
        } else {
            str = "";
        }
        this.f12753d = str;
        this.f12750a = i7;
        this.f12751b = i8;
        this.f12752c = Integer.MIN_VALUE;
        this.e = "";
    }

    public BitmapShader a(Bitmap bitmap, int i6, int i7, int i8) {
        if (this.f12750a == i6 && this.f12751b == i7 && this.f12752c == i8) {
            Bitmap bitmap2 = (Bitmap) ((WeakReference) this.f12753d).get();
            BitmapShader bitmapShader = (BitmapShader) ((WeakReference) this.e).get();
            if (bitmap2 == bitmap && bitmapShader != null && !bitmap2.isRecycled()) {
                return bitmapShader;
            }
        }
        return null;
    }

    public void b() {
        int i6;
        int i7 = this.f12752c;
        if (i7 == Integer.MIN_VALUE) {
            i6 = this.f12750a;
        } else {
            i6 = i7 + this.f12751b;
        }
        this.f12752c = i6;
        this.e = ((String) this.f12753d) + i6;
    }

    public void c() {
        if (this.f12752c != Integer.MIN_VALUE) {
        } else {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public C0850k3(Bitmap bitmap, int i6, int i7, int i8, BitmapShader bitmapShader) {
        this.f12753d = new WeakReference(bitmap);
        this.f12750a = i6;
        this.f12751b = i7;
        this.f12752c = i8;
        this.e = new WeakReference(bitmapShader);
    }
}
