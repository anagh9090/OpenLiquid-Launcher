package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.graphics.Bitmap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i3 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18376k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Bitmap f18377l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j3 f18378m;

    public /* synthetic */ i3(j3 j3Var, Bitmap bitmap, int i6) {
        this.f18376k = i6;
        this.f18378m = j3Var;
        this.f18377l = bitmap;
    }

    private final void a() {
        if (!this.f18378m.isCancelled()) {
            j3 j3Var = this.f18378m;
            l3 l3Var = j3Var.f18417i;
            k3 k3Var = j3Var.f18411a;
            long[] jArr = j3Var.g;
            Bitmap bitmap = this.f18377l;
            l3Var.getClass();
            Objects.toString(k3Var);
            Objects.toString(bitmap);
            ContentValues contentValues = new ContentValues();
            contentValues.put("componentName", k3Var.f24799a.flattenToShortString());
            contentValues.put("profileId", Long.valueOf(l3Var.e.f(k3Var.f24800b)));
            contentValues.put("size", k3Var.f18423d);
            contentValues.put("packageName", k3Var.f24799a.getPackageName());
            contentValues.put("version", Long.valueOf(jArr[0]));
            contentValues.put("lastUpdated", Long.valueOf(jArr[1]));
            contentValues.put("preview_bitmap", f3.s(bitmap));
            h3 h3Var = l3Var.g;
            if (!h3Var.f23785a) {
                try {
                    ((com.luutinhit.weather.g) h3Var.f23787c).getWritableDatabase().insertWithOnConflict((String) h3Var.f23786b, null, contentValues, 5);
                } catch (SQLiteFullException unused) {
                    h3Var.f23785a = true;
                } catch (SQLiteException unused2) {
                }
            }
            this.f18378m.f18416h = this.f18377l;
            return;
        }
        synchronized (this.f18378m.f18417i.f18439b) {
            this.f18378m.f18417i.f18439b.add(this.f18377l);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18376k) {
            case 0:
                a();
                return;
            default:
                synchronized (this.f18378m.f18417i.f18439b) {
                    this.f18378m.f18417i.f18439b.add(this.f18377l);
                }
                return;
        }
    }
}
