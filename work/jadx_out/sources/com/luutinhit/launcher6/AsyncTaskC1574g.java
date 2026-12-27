package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.os.AsyncTask;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: com.luutinhit.launcher6.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AsyncTaskC1574g extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18268b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18269c;

    public /* synthetic */ AsyncTaskC1574g(int i6, Object obj, Object obj2) {
        this.f18267a = i6;
        this.f18268b = obj;
        this.f18269c = obj2;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f18267a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f18268b;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((AppWidgetHost) this.f18269c).deleteAppWidgetId(((Integer) obj).intValue());
                }
                return null;
            case 1:
                ((V1) this.f18268b).deleteAppWidgetId(((C1557b2) this.f18269c).f17833B);
                return null;
            default:
                try {
                    return ((androidx.emoji2.text.m) this.f18269c).b();
                } catch (Exception unused) {
                    return null;
                }
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        h0.d dVar;
        int i6;
        h0.d dVar2;
        int i7;
        switch (this.f18267a) {
            case 2:
                h0.e eVar = (h0.e) obj;
                W1 w1 = (W1) this.f18268b;
                switch (w1.f17425a) {
                    case 0:
                        TextViewCustomFont textViewCustomFont = ((C1553a2) w1.f17426b).f17570s;
                        Objects.toString(textViewCustomFont.getText());
                        Objects.toString(eVar);
                        if (eVar != null && (dVar = eVar.f21611d) != null) {
                            if (dVar != null) {
                                i6 = dVar.f21604d;
                            } else {
                                i6 = 0;
                            }
                            w1.f17427c.setBackgroundColor(i6);
                            Objects.toString(textViewCustomFont.getText());
                            return;
                        }
                        return;
                    default:
                        C1553a2 c1553a2 = (C1553a2) w1.f17426b;
                        if (eVar != null && (dVar2 = eVar.f21611d) != null) {
                            if (dVar2 != null) {
                                i7 = dVar2.f21604d;
                            } else {
                                i7 = -16777216;
                            }
                            w1.f17427c.setBackgroundColor(i7);
                            Objects.toString(c1553a2.f17570s.getText());
                            return;
                        }
                        return;
                }
            default:
                super.onPostExecute(obj);
                return;
        }
    }

    public AsyncTaskC1574g(androidx.emoji2.text.m mVar, W1 w1) {
        this.f18267a = 2;
        this.f18269c = mVar;
        this.f18268b = w1;
    }
}
