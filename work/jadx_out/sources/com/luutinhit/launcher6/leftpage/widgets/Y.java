package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import j4.InterfaceC1843a;

/* loaded from: classes.dex */
public final /* synthetic */ class Y implements InterfaceC1843a {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18822k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f18823l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f18824m;

    public /* synthetic */ Y(int i6, PhotoWidget photoWidget) {
        this.f18823l = i6;
        this.f18824m = photoWidget;
    }

    @Override // j4.InterfaceC1843a
    public final void run() {
        int i6 = this.f18823l;
        Object obj = this.f18824m;
        switch (this.f18822k) {
            case 0:
                int i7 = PhotoWidget.f18762k1;
                PhotoWidget photoWidget = (PhotoWidget) obj;
                if (photoWidget != null && photoWidget.getTargetWidgetId() == i6) {
                    photoWidget.L0(photoWidget.getContext(), true);
                    return;
                }
                return;
            default:
                int i8 = PhotoWidget.f18762k1;
                Context context = (Context) obj;
                f0 c6 = f0.c(context);
                if (i6 > 0) {
                    SQLiteDatabase writableDatabase = c6.getWritableDatabase();
                    writableDatabase.beginTransaction();
                    try {
                        String valueOf = String.valueOf(i6);
                        writableDatabase.delete("widget_photos", "widget_id = ?", new String[]{valueOf});
                        writableDatabase.delete("widget_meta", "widget_id = ?", new String[]{valueOf});
                        writableDatabase.setTransactionSuccessful();
                        c6.f18863l.remove(Integer.valueOf(i6));
                        c6.f18862k.remove(Integer.valueOf(i6));
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                c6.l(context);
                context.getSharedPreferences("photo_widget_prefs", 0).edit().remove("selected_photo_uris_" + i6).apply();
                e5.b.x(context).edit().remove("appwidget_" + i6).apply();
                return;
        }
    }

    public /* synthetic */ Y(Context context, int i6) {
        this.f18824m = context;
        this.f18823l = i6;
    }
}
