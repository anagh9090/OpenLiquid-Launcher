package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class P0 extends AbstractC1584i1 {

    /* renamed from: C, reason: collision with root package name */
    public boolean f17266C;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f17265B = new ArrayList();

    /* renamed from: D, reason: collision with root package name */
    public final ArrayList f17267D = new ArrayList();

    public P0() {
        this.f18358l = 2;
        this.f18356A = com.luutinhit.launcher6.compat.q.b();
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final void d(Context context, ContentValues contentValues) {
        super.d(context, contentValues);
        contentValues.put("title", this.f18371y.toString());
        contentValues.put("options", Integer.valueOf(this.f18368v));
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final void e() {
        this.f17267D.clear();
    }

    public final void f(W2 w22) {
        this.f17265B.add(w22);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f17267D;
            if (i7 >= arrayList.size()) {
                break;
            }
            ((O0) arrayList.get(i7)).y(w22);
            i7++;
        }
        while (true) {
            ArrayList arrayList2 = this.f17267D;
            if (i6 < arrayList2.size()) {
                ((O0) arrayList2.get(i6)).v();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void g(W2 w22) {
        this.f17265B.remove(w22);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f17267D;
            if (i7 >= arrayList.size()) {
                break;
            }
            ((O0) arrayList.get(i7)).A(w22);
            i7++;
        }
        while (true) {
            ArrayList arrayList2 = this.f17267D;
            if (i6 < arrayList2.size()) {
                ((O0) arrayList2.get(i6)).v();
                i6++;
            } else {
                return;
            }
        }
    }

    public final void h(int i6, Context context, boolean z5) {
        int i7 = this.f18368v;
        if (z5) {
            this.f18368v = i6 | i7;
        } else {
            this.f18368v = (~i6) & i7;
        }
        if (context != null && i7 != this.f18368v) {
            LauncherModel.G(context, this);
        }
    }

    @Override // com.luutinhit.launcher6.AbstractC1584i1
    public final String toString() {
        return "FolderInfo(id=" + this.f18357k + " type=" + this.f18358l + " container=" + this.f18359m + " screen=" + this.f18360n + " cellX=" + this.f18361o + " cellY=" + this.f18362p + " spanX=" + this.f18363q + " spanY=" + this.f18364r + " dropPos=" + Arrays.toString((int[]) null) + ")";
    }
}
