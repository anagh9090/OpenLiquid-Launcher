package m;

import O.C0072e;
import O.InterfaceC0071d;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* renamed from: m.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1899E {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0071d interfaceC0071d;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                interfaceC0071d = new R0.f(clipData, 3);
            } else {
                C0072e c0072e = new C0072e();
                c0072e.f2244l = clipData;
                c0072e.f2245m = 3;
                interfaceC0071d = c0072e;
            }
            O.S.l(textView, interfaceC0071d.b());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0071d interfaceC0071d;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC0071d = new R0.f(clipData, 3);
        } else {
            C0072e c0072e = new C0072e();
            c0072e.f2244l = clipData;
            c0072e.f2245m = 3;
            interfaceC0071d = c0072e;
        }
        O.S.l(view, interfaceC0071d.b());
        return true;
    }
}
