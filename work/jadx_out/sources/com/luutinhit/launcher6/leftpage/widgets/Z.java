package com.luutinhit.launcher6.leftpage.widgets;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes.dex */
public final /* synthetic */ class Z implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        int i6 = PhotoWidget.f18762k1;
        if (str.startsWith("appwidget_") && str.endsWith(".jpg")) {
            return true;
        }
        return false;
    }
}
