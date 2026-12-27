package M3;

import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f2124k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A3.h f2125l;

    public b(A3.h hVar, long j6) {
        this.f2125l = hVar;
        this.f2124k = j6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00da, code lost:
    
        if (r10 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d3, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0044, code lost:
    
        if (r4 != null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d1, code lost:
    
        if (r10 == null) goto L54;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri uri;
        long j6;
        String string;
        c cVar = (c) this.f2125l.f144l;
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                Cursor query = cVar.f2126a.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI.buildUpon().appendQueryParameter("remove_duplicate_entries", "true").build(), new String[]{"contact_id", "display_name", "data1", "photo_thumb_uri", "contact_last_updated_timestamp", "is_super_primary", "is_primary", "_id"}, null, null, "display_name COLLATE LOCALIZED ASC, contact_id ASC, is_super_primary DESC, is_primary DESC, _id ASC");
                if (query != null) {
                    try {
                        int columnIndex = query.getColumnIndex("contact_id");
                        int columnIndex2 = query.getColumnIndex("display_name");
                        int columnIndex3 = query.getColumnIndex("data1");
                        int columnIndex4 = query.getColumnIndex("photo_thumb_uri");
                        int columnIndex5 = query.getColumnIndex("contact_last_updated_timestamp");
                        if (columnIndex >= 0 && columnIndex2 >= 0 && columnIndex3 >= 0) {
                            long j7 = Long.MIN_VALUE;
                            while (query.moveToNext()) {
                                long j8 = query.getLong(columnIndex);
                                if (j8 != j7) {
                                    String string2 = query.getString(columnIndex2);
                                    String string3 = query.getString(columnIndex3);
                                    if (string3 != null && !string3.isEmpty()) {
                                        if (columnIndex4 >= 0 && (string = query.getString(columnIndex4)) != null && !string.isEmpty()) {
                                            uri = Uri.parse(string);
                                        } else {
                                            uri = null;
                                        }
                                        if (columnIndex5 >= 0) {
                                            j6 = query.getLong(columnIndex5);
                                        } else {
                                            j6 = 0;
                                        }
                                        arrayList.add(new N3.a(j8, string2, string3, uri, j6));
                                        j7 = j8;
                                    }
                                }
                            }
                        }
                    } catch (SecurityException e) {
                        e = e;
                        cursor = query;
                        e.printStackTrace();
                    } catch (Exception e4) {
                        e = e4;
                        cursor = query;
                        e.printStackTrace();
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                query.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (SecurityException e6) {
            e = e6;
        } catch (Exception e7) {
            e = e7;
        }
        cVar.f2128c.post(new A1.d(this, arrayList, 12, false));
    }
}
