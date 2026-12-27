package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class W2 extends AbstractC1584i1 {

    /* renamed from: B, reason: collision with root package name */
    public Intent f17428B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f17429C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f17430D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f17431E;

    /* renamed from: F, reason: collision with root package name */
    public Intent.ShortcutIconResource f17432F;

    /* renamed from: G, reason: collision with root package name */
    public Bitmap f17433G;

    /* renamed from: I, reason: collision with root package name */
    public int f17435I;

    /* renamed from: J, reason: collision with root package name */
    public int f17436J;

    /* renamed from: L, reason: collision with root package name */
    public Intent f17438L;

    /* renamed from: H, reason: collision with root package name */
    public int f17434H = 0;

    /* renamed from: K, reason: collision with root package name */
    public int f17437K = 0;

    public W2() {
        this.f18358l = 1;
    }

    public static W2 f(com.luutinhit.launcher6.compat.f fVar, Context context) {
        W2 w22 = new W2();
        w22.f18356A = fVar.f();
        w22.f18371y = f3.J(fVar.e());
        w22.f18372z = com.luutinhit.launcher6.compat.r.e(context).b(fVar.e(), fVar.f());
        w22.f17429C = false;
        w22.f17428B = C1558c.h(context, fVar, fVar.f());
        w22.f18358l = 0;
        w22.f17437K = C1558c.g(fVar);
        return w22;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final Intent b() {
        return this.f17428B;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final boolean c() {
        if (this.f17434H != 0) {
            return true;
        }
        return false;
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final void d(Context context, ContentValues contentValues) {
        String str;
        Bitmap bitmap;
        super.d(context, contentValues);
        CharSequence charSequence = this.f18371y;
        String str2 = null;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        contentValues.put("title", str);
        Intent intent = this.f17438L;
        if (intent != null) {
            str2 = intent.toUri(0);
        } else {
            Intent intent2 = this.f17428B;
            if (intent2 != null) {
                str2 = intent2.toUri(0);
            }
        }
        contentValues.put("intent", str2);
        contentValues.put("restored", Integer.valueOf(this.f17435I));
        if (this.f17429C) {
            contentValues.put("iconType", (Integer) 1);
            Bitmap bitmap2 = this.f17433G;
            if (bitmap2 != null) {
                contentValues.put("icon", f3.s(bitmap2));
                return;
            }
            return;
        }
        if (!this.f17430D && (bitmap = this.f17433G) != null) {
            contentValues.put("icon", f3.s(bitmap));
        }
        if (this.f17432F != null) {
            contentValues.put("iconType", (Integer) 0);
            contentValues.put("iconPackage", this.f17432F.packageName);
            contentValues.put("iconResource", this.f17432F.resourceName);
        }
    }

    public final ComponentName g() {
        Intent intent = this.f17438L;
        if (intent != null) {
            return intent.getComponent();
        }
        return this.f17428B.getComponent();
    }

    public final boolean h(int i6) {
        if ((i6 & this.f17435I) != 0) {
            return true;
        }
        return false;
    }

    public final void i(X0 x02) {
        boolean z5;
        if (this.f17431E && this.f18359m >= 0 && this.f18367u >= 9) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f18358l == 0) {
            Intent intent = this.f17438L;
            if (intent == null) {
                intent = this.f17428B;
            }
            x02.B(this, intent, this.f18356A, z5);
        }
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final String toString() {
        String str;
        Intent intent = this.f17428B;
        if (intent != null) {
            try {
                str = intent.toString();
            } catch (Throwable unused) {
                ComponentName component = this.f17428B.getComponent();
                if (component != null) {
                    str = component.flattenToShortString();
                } else {
                    str = "intent@" + Integer.toHexString(System.identityHashCode(this.f17428B));
                }
            }
        } else {
            str = "null";
        }
        return "ShortcutInfo(title=" + ((Object) this.f18371y) + " intent=" + str + " id=" + this.f18357k + " type=" + this.f18358l + " container=" + this.f18359m + " screen=" + this.f18360n + " cellX=" + this.f18361o + " cellY=" + this.f18362p + " spanX=" + this.f18363q + " spanY=" + this.f18364r + " dropPos=" + Arrays.toString((int[]) null) + " user=" + this.f18356A + ")";
    }
}
