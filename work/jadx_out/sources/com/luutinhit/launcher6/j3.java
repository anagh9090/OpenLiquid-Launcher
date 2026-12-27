package com.luutinhit.launcher6;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Parcelable;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class j3 extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final k3 f18411a;

    /* renamed from: b, reason: collision with root package name */
    public final Parcelable f18412b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18413c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18414d;
    public final WeakReference e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f18415f;
    public long[] g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f18416h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l3 f18417i;

    public j3(l3 l3Var, k3 k3Var, Parcelable parcelable, int i6, int i7, B3.f fVar) {
        Context context;
        this.f18417i = l3Var;
        this.f18411a = k3Var;
        this.f18412b = parcelable;
        this.f18413c = i7;
        this.f18414d = i6;
        this.e = new WeakReference(fVar);
        if (fVar != null) {
            context = fVar.getContext();
        } else {
            context = null;
        }
        this.f18415f = new WeakReference(w3.j0.l(context));
        String.format("%s, %s, %d, %d", k3Var, parcelable, Integer.valueOf(i7), Integer.valueOf(i6));
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Bitmap bitmap;
        int i6;
        if (isCancelled() || this.e.get() == null) {
            return null;
        }
        synchronized (this.f18417i.f18439b) {
            try {
                Iterator it = this.f18417i.f18439b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        bitmap = (Bitmap) it.next();
                        if (bitmap != null && !bitmap.isRecycled() && bitmap.isMutable() && bitmap.getWidth() == this.f18414d && bitmap.getHeight() == this.f18413c) {
                            this.f18417i.f18439b.remove(bitmap);
                            break;
                        }
                    } else {
                        bitmap = null;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(this.f18414d, this.f18413c, Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = bitmap;
        if (isCancelled()) {
            return bitmap2;
        }
        Bitmap d6 = this.f18417i.d(this.f18411a, bitmap2, this);
        if (!isCancelled() && d6 == null) {
            this.g = this.f18417i.b(this.f18411a.f24799a.getPackageName());
            l3 l3Var = this.f18417i;
            Launcher launcher = (Launcher) this.f18415f.get();
            Parcelable parcelable = this.f18412b;
            int i7 = this.f18414d;
            int i8 = this.f18413c;
            l3Var.getClass();
            Objects.toString(launcher);
            Objects.toString(parcelable);
            Objects.toString(bitmap2);
            if (parcelable instanceof C1561c2) {
                return l3Var.a(launcher, (C1561c2) parcelable, i7, bitmap2, null);
            }
            ResolveInfo resolveInfo = (ResolveInfo) parcelable;
            Objects.toString(launcher);
            Objects.toString(resolveInfo);
            Objects.toString(bitmap2);
            Canvas canvas = new Canvas();
            if (bitmap2 == null) {
                bitmap2 = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                canvas.setBitmap(bitmap2);
            } else if (bitmap2.getWidth() == i7 && bitmap2.getHeight() == i8) {
                canvas.setBitmap(bitmap2);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            } else {
                throw new RuntimeException("Improperly sized bitmap passed as argument");
            }
            Drawable c6 = l3Var.c(l3Var.f18441d.s(resolveInfo.activityInfo));
            c6.setFilterBitmap(true);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            c6.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            c6.setAlpha(15);
            Resources resources = l3Var.f18440c.getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.shortcut_preview_padding_top);
            int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.shortcut_preview_padding_left);
            int dimensionPixelOffset3 = (i7 - dimensionPixelOffset2) - resources.getDimensionPixelOffset(R.dimen.shortcut_preview_padding_right);
            c6.setBounds(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2 + dimensionPixelOffset3, dimensionPixelOffset3 + dimensionPixelOffset);
            c6.draw(canvas);
            if (launcher != null && launcher.getDeviceProfile() != null) {
                i6 = launcher.getDeviceProfile().f17776G;
            } else {
                Rect rect = f3.f18250a;
                i6 = T1.b().e.f18282h;
            }
            c6.setAlpha(255);
            c6.setColorFilter(null);
            c6.setBounds(0, 0, i6, i6);
            c6.draw(canvas);
            canvas.setBitmap(null);
            return bitmap2;
        }
        return d6;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Objects.toString(bitmap);
        if (bitmap != null) {
            this.f18417i.f18445j.post(new i3(this, bitmap, 1));
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Objects.toString(bitmap);
        B3.f fVar = (B3.f) this.e.get();
        l3 l3Var = this.f18417i;
        if (fVar != null && !isCancelled()) {
            Objects.toString(bitmap);
            if (bitmap != null) {
                fVar.f548n.setBitmap(bitmap);
                fVar.f548n.setAlpha(0.0f);
                fVar.f548n.animate().alpha(1.0f).setDuration(90L);
            }
            if (this.g != null && bitmap != null) {
                l3Var.f18445j.post(new i3(this, bitmap, 0));
                return;
            } else {
                this.f18416h = bitmap;
                return;
            }
        }
        if (bitmap != null) {
            l3Var.f18445j.post(new RunnableC1648s1(9, this, bitmap));
        }
    }
}
