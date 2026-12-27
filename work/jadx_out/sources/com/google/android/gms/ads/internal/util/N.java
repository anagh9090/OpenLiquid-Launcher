package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.graphics.Rect;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1394wd;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class N extends L {
    @Override // com.bumptech.glide.manager.e
    public final void A(final Activity activity) {
        boolean isInMultiWindowMode;
        int i6;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14535W0)).booleanValue() && A1.r.f67A.g.d().B() == null) {
            isInMultiWindowMode = activity.isInMultiWindowMode();
            if (!isInMultiWindowMode) {
                Window window = activity.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                i6 = attributes.layoutInDisplayCutoutMode;
                if (1 != i6) {
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                }
                activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.google.android.gms.ads.internal.util.M
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        int i7;
                        DisplayCutout displayCutout;
                        List<Rect> boundingRects;
                        A1.r rVar = A1.r.f67A;
                        if (rVar.g.d().B() == null) {
                            displayCutout = windowInsets.getDisplayCutout();
                            C1394wd c1394wd = rVar.g;
                            String str = "";
                            if (displayCutout != null) {
                                H d6 = c1394wd.d();
                                boundingRects = displayCutout.getBoundingRects();
                                for (Rect rect : boundingRects) {
                                    Locale locale = Locale.US;
                                    String str2 = rect.left + "," + rect.top + "," + rect.right + "," + rect.bottom;
                                    if (!TextUtils.isEmpty(str)) {
                                        str = str.concat("|");
                                    }
                                    str = str.concat(str2);
                                }
                                d6.c(str);
                            } else {
                                c1394wd.d().c("");
                            }
                        }
                        Window window2 = activity.getWindow();
                        WindowManager.LayoutParams attributes2 = window2.getAttributes();
                        i7 = attributes2.layoutInDisplayCutoutMode;
                        if (2 != i7) {
                            attributes2.layoutInDisplayCutoutMode = 2;
                            window2.setAttributes(attributes2);
                        }
                        return view.onApplyWindowInsets(windowInsets);
                    }
                });
            }
        }
    }

    @Override // com.bumptech.glide.manager.e
    public final int z(AudioManager audioManager) {
        int streamMinVolume;
        streamMinVolume = audioManager.getStreamMinVolume(3);
        return streamMinVolume;
    }
}
