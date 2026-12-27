package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.Keep;
import com.google.android.renderscript.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

@Keep
/* loaded from: classes.dex */
public class CommonAppTypeParser implements InterfaceC1586j {
    private static final int RESTORE_FLAG_BIT_SHIFT = 4;
    public static final int SUPPORTED_TYPE_COUNT = 7;
    private static final String TAG = "CommonAppTypeParser";
    final Context mContext;
    private final long mItemId;
    final int mResId;
    Intent parsedIntent;
    String parsedTitle;
    ContentValues parsedValues;

    public CommonAppTypeParser(long j6, int i6, Context context) {
        this.mItemId = j6;
        this.mContext = context;
        this.mResId = getResourceForItemType(i6);
    }

    public static int decodeItemTypeFromFlag(int i6) {
        return (i6 & 240) >> 4;
    }

    public static int encodeItemTypeToFlag(int i6) {
        return i6 << 4;
    }

    public static int getResourceForItemType(int i6) {
        switch (i6) {
            case 1:
                return R.xml.app_target_phone;
            case 2:
                return R.xml.app_target_messenger;
            case 3:
                return R.xml.app_target_email;
            case 4:
                return R.xml.app_target_browser;
            case 5:
                return R.xml.app_target_gallery;
            case 6:
                return R.xml.app_target_camera;
            default:
                return 0;
        }
    }

    public boolean findDefaultApp() {
        if (this.mResId == 0) {
            return false;
        }
        this.parsedIntent = null;
        this.parsedValues = null;
        Q q5 = new Q(this);
        XmlResourceParser xml = q5.f18427c.getXml(q5.f18428d);
        try {
            C1594l.b(xml, q5.e);
            V v5 = new V(q5);
            int depth = xml.getDepth();
            long j6 = -1;
            while (true) {
                int next = xml.next();
                if (next == 3 && xml.getDepth() <= depth) {
                    break;
                }
                if (next == 2 && j6 <= -1 && "favorite".equals(xml.getName())) {
                    j6 = v5.a(xml);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
        xml.close();
        if (this.parsedValues == null || this.parsedIntent == null) {
            return false;
        }
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1586j
    public long generateNewItemId() {
        return this.mItemId;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1586j
    public long insertAndCheck(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        this.parsedValues = contentValues;
        contentValues.put("iconType", (Integer) null);
        contentValues.put("iconPackage", (String) null);
        contentValues.put("iconResource", (String) null);
        contentValues.put("icon", (byte[]) null);
        return 1L;
    }
}
