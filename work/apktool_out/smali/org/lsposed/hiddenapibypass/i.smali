.class public abstract Lorg/lsposed/hiddenapibypass/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lsun/misc/Unsafe;

.field public static final b:J

.field public static final c:J

.field public static final d:J

.field public static final e:J

.field public static final f:J


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-class v0, Lsun/misc/Unsafe;

    .line 7
    .line 8
    const-string v1, "getUnsafe"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lsun/misc/Unsafe;

    .line 20
    .line 21
    sput-object v0, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 22
    .line 23
    sget-object v0, Lorg/lsposed/hiddenapibypass/g;->b:[J

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lorg/lsposed/hiddenapibypass/i;->e()[J

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lorg/lsposed/hiddenapibypass/g;->b:[J

    .line 32
    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    sput-object v0, Lorg/lsposed/hiddenapibypass/g;->b:[J

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 45
    aget-wide v2, v0, v1

    .line 46
    .line 47
    sput-wide v2, Lorg/lsposed/hiddenapibypass/i;->b:J

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    aget-wide v3, v0, v2

    .line 51
    .line 52
    const/4 v3, 0x2

    .line 53
    aget-wide v4, v0, v3

    .line 54
    .line 55
    sput-wide v4, Lorg/lsposed/hiddenapibypass/i;->c:J

    .line 56
    .line 57
    const/4 v3, 0x3

    .line 58
    aget-wide v6, v0, v3

    .line 59
    .line 60
    sput-wide v6, Lorg/lsposed/hiddenapibypass/i;->d:J

    .line 61
    .line 62
    const/4 v3, 0x4

    .line 63
    aget-wide v8, v0, v3

    .line 64
    .line 65
    const/4 v3, 0x5

    .line 66
    aget-wide v10, v0, v3

    .line 67
    .line 68
    invoke-static/range {v4 .. v9}, Lorg/lsposed/hiddenapibypass/i;->f(JJJ)[J

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    aget-wide v3, v0, v1

    .line 73
    .line 74
    sput-wide v3, Lorg/lsposed/hiddenapibypass/i;->e:J

    .line 75
    .line 76
    aget-wide v1, v0, v2

    .line 77
    .line 78
    sput-wide v1, Lorg/lsposed/hiddenapibypass/i;->f:J

    .line 79
    .line 80
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 81
    .line 82
    const/16 v1, 0x25

    .line 83
    .line 84
    if-ge v0, v1, :cond_2

    .line 85
    .line 86
    const-string v2, "i"

    .line 87
    .line 88
    const-string v3, "j"

    .line 89
    .line 90
    invoke-static {v2, v3}, Lorg/lsposed/hiddenapibypass/i;->c(Ljava/lang/String;Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    :cond_2
    if-ge v0, v1, :cond_3

    .line 95
    .line 96
    const-string v0, "s"

    .line 97
    .line 98
    const-string v1, "t"

    .line 99
    .line 100
    invoke-static {v0, v1}, Lorg/lsposed/hiddenapibypass/i;->c(Ljava/lang/String;Ljava/lang/String;)Z
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    :cond_3
    return-void

    .line 104
    :catch_0
    move-exception v0

    .line 105
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 106
    .line 107
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    throw v1
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public static varargs a([Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lorg/lsposed/hiddenapibypass/g;->a:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    new-array p0, p0, [Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lorg/lsposed/hiddenapibypass/i;->g([Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static varargs b(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p1, "this object is not an instance of the given class"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :cond_1
    :goto_0
    new-array v2, v1, [Ljava/lang/Class;

    .line 21
    .line 22
    const-class v3, [Ljava/lang/Object;

    .line 23
    .line 24
    aput-object v3, v2, v0

    .line 25
    .line 26
    const-class v3, Lorg/lsposed/hiddenapibypass/d;

    .line 27
    .line 28
    const-string v4, "invoke"

    .line 29
    .line 30
    invoke-virtual {v3, v4, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {v6, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 35
    .line 36
    .line 37
    sget-object v2, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 38
    .line 39
    sget-wide v3, Lorg/lsposed/hiddenapibypass/i;->d:J

    .line 40
    .line 41
    invoke-virtual {v2, p0, v3, v4}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    const-wide/16 v7, 0x0

    .line 46
    .line 47
    const-string p0, "Cannot find matching method"

    .line 48
    .line 49
    cmp-long v5, v3, v7

    .line 50
    .line 51
    if-eqz v5, :cond_f

    .line 52
    .line 53
    invoke-virtual {v2, v3, v4}, Lsun/misc/Unsafe;->getInt(J)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const/4 v11, 0x0

    .line 58
    :goto_1
    if-ge v11, v2, :cond_e

    .line 59
    .line 60
    int-to-long v7, v11

    .line 61
    sget-wide v9, Lorg/lsposed/hiddenapibypass/i;->e:J

    .line 62
    .line 63
    mul-long v7, v7, v9

    .line 64
    .line 65
    add-long/2addr v7, v3

    .line 66
    sget-wide v9, Lorg/lsposed/hiddenapibypass/i;->f:J

    .line 67
    .line 68
    add-long/2addr v9, v7

    .line 69
    sget-object v5, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 70
    .line 71
    sget-wide v7, Lorg/lsposed/hiddenapibypass/i;->b:J

    .line 72
    .line 73
    invoke-virtual/range {v5 .. v10}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {p2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_d

    .line 85
    .line 86
    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    sget-object v7, Lorg/lsposed/hiddenapibypass/g;->a:Ljava/util/HashSet;

    .line 91
    .line 92
    array-length v7, v5

    .line 93
    array-length v8, p3

    .line 94
    if-eq v7, v8, :cond_2

    .line 95
    .line 96
    goto/16 :goto_3

    .line 97
    .line 98
    :cond_2
    const/4 v7, 0x0

    .line 99
    :goto_2
    array-length v8, v5

    .line 100
    if-ge v7, v8, :cond_c

    .line 101
    .line 102
    aget-object v8, v5, v7

    .line 103
    .line 104
    invoke-virtual {v8}, Ljava/lang/Class;->isPrimitive()Z

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    if-eqz v8, :cond_a

    .line 109
    .line 110
    aget-object v8, v5, v7

    .line 111
    .line 112
    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 113
    .line 114
    if-ne v8, v9, :cond_3

    .line 115
    .line 116
    aget-object v9, p3, v7

    .line 117
    .line 118
    instance-of v9, v9, Ljava/lang/Integer;

    .line 119
    .line 120
    if-nez v9, :cond_3

    .line 121
    .line 122
    goto/16 :goto_3

    .line 123
    .line 124
    :cond_3
    sget-object v9, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 125
    .line 126
    if-ne v8, v9, :cond_4

    .line 127
    .line 128
    aget-object v9, p3, v7

    .line 129
    .line 130
    instance-of v9, v9, Ljava/lang/Byte;

    .line 131
    .line 132
    if-nez v9, :cond_4

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_4
    sget-object v9, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 136
    .line 137
    if-ne v8, v9, :cond_5

    .line 138
    .line 139
    aget-object v9, p3, v7

    .line 140
    .line 141
    instance-of v9, v9, Ljava/lang/Character;

    .line 142
    .line 143
    if-nez v9, :cond_5

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_5
    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 147
    .line 148
    if-ne v8, v9, :cond_6

    .line 149
    .line 150
    aget-object v9, p3, v7

    .line 151
    .line 152
    instance-of v9, v9, Ljava/lang/Boolean;

    .line 153
    .line 154
    if-nez v9, :cond_6

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_6
    sget-object v9, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 158
    .line 159
    if-ne v8, v9, :cond_7

    .line 160
    .line 161
    aget-object v9, p3, v7

    .line 162
    .line 163
    instance-of v9, v9, Ljava/lang/Double;

    .line 164
    .line 165
    if-nez v9, :cond_7

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_7
    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 169
    .line 170
    if-ne v8, v9, :cond_8

    .line 171
    .line 172
    aget-object v9, p3, v7

    .line 173
    .line 174
    instance-of v9, v9, Ljava/lang/Float;

    .line 175
    .line 176
    if-nez v9, :cond_8

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_8
    sget-object v9, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 180
    .line 181
    if-ne v8, v9, :cond_9

    .line 182
    .line 183
    aget-object v9, p3, v7

    .line 184
    .line 185
    instance-of v9, v9, Ljava/lang/Long;

    .line 186
    .line 187
    if-nez v9, :cond_9

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_9
    sget-object v9, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    .line 191
    .line 192
    if-ne v8, v9, :cond_b

    .line 193
    .line 194
    aget-object v8, p3, v7

    .line 195
    .line 196
    instance-of v8, v8, Ljava/lang/Short;

    .line 197
    .line 198
    if-nez v8, :cond_b

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_a
    aget-object v8, p3, v7

    .line 202
    .line 203
    if-eqz v8, :cond_b

    .line 204
    .line 205
    aget-object v9, v5, v7

    .line 206
    .line 207
    invoke-virtual {v9, v8}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v8

    .line 211
    if-nez v8, :cond_b

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_b
    add-int/2addr v7, v1

    .line 215
    goto :goto_2

    .line 216
    :cond_c
    invoke-virtual {v6, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    return-object p0

    .line 221
    :cond_d
    :goto_3
    add-int/2addr v11, v1

    .line 222
    goto/16 :goto_1

    .line 223
    .line 224
    :cond_e
    new-instance p1, Ljava/lang/NoSuchMethodException;

    .line 225
    .line 226
    invoke-direct {p1, p0}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p1

    .line 230
    :cond_f
    new-instance p1, Ljava/lang/NoSuchMethodException;

    .line 231
    .line 232
    invoke-direct {p1, p0}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p1
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public static c(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 13

    .line 1
    const-class v0, Lorg/lsposed/hiddenapibypass/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {v0, p0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-virtual {p0, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lf1/a;->q()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {v4, p0}, Lf1/a;->o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-static {}, Lf1/a;->q()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0, v2}, Lf1/a;->o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sget-object v5, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 36
    .line 37
    sget-wide v7, Lorg/lsposed/hiddenapibypass/i;->c:J

    .line 38
    .line 39
    invoke-virtual {v5, v6, v7, v8}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 40
    .line 41
    .line 42
    move-result-wide v11

    .line 43
    invoke-virtual {v5, p0, v7, v8}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v9
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    :try_start_1
    invoke-virtual/range {v5 .. v10}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 48
    .line 49
    .line 50
    invoke-static {v6}, Lorg/lsposed/hiddenapibypass/h;->f(Ljava/lang/invoke/MethodHandle;)Ljava/lang/reflect/Member;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Ljava/lang/reflect/Field;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 60
    if-ne v2, v0, :cond_0

    .line 61
    .line 62
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    if-eqz p0, :cond_0

    .line 71
    .line 72
    :goto_0
    move-wide v9, v11

    .line 73
    goto :goto_1

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    move-object p0, v0

    .line 76
    move-wide v9, v11

    .line 77
    goto :goto_2

    .line 78
    :cond_0
    const/4 v3, 0x0

    .line 79
    goto :goto_0

    .line 80
    :goto_1
    :try_start_3
    invoke-virtual/range {v5 .. v10}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 81
    .line 82
    .line 83
    return v3

    .line 84
    :catchall_1
    move-exception v0

    .line 85
    move-wide v9, v11

    .line 86
    move-object p0, v0

    .line 87
    :goto_2
    sget-object v5, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 88
    .line 89
    sget-wide v7, Lorg/lsposed/hiddenapibypass/i;->c:J

    .line 90
    .line 91
    invoke-virtual/range {v5 .. v10}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 92
    .line 93
    .line 94
    throw p0
    :try_end_3
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/LinkageError; {:try_start_3 .. :try_end_3} :catch_0

    .line 95
    :catch_0
    return v1
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method public static d(J)Z
    .locals 4

    .line 1
    sget-object v0, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 2
    .line 3
    const-class v1, Lorg/lsposed/hiddenapibypass/f;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p0, p1}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    const-wide/16 v1, 0x0

    .line 10
    .line 11
    cmp-long v3, p0, v1

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p0, p1}, Lsun/misc/Unsafe;->getInt(J)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/4 p1, 0x4

    .line 20
    if-ne p0, p1, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static e()[J
    .locals 16

    .line 1
    sget-object v0, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 2
    .line 3
    const-string v1, "artMethod"

    .line 4
    .line 5
    const-class v2, Lorg/lsposed/hiddenapibypass/c;

    .line 6
    .line 7
    invoke-virtual {v2, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    const-string v1, "declaringClass"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    const-string v5, "artFieldOrMethod"

    .line 26
    .line 27
    const-class v6, Lorg/lsposed/hiddenapibypass/e;

    .line 28
    .line 29
    invoke-virtual {v6, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v0, v5}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v5

    .line 37
    const-string v7, "methods"

    .line 38
    .line 39
    const-class v8, Lorg/lsposed/hiddenapibypass/b;

    .line 40
    .line 41
    invoke-virtual {v8, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v0, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v9

    .line 49
    :try_start_0
    const-string v7, "fields"

    .line 50
    .line 51
    invoke-virtual {v8, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    invoke-virtual {v0, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v7
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    move-wide v11, v7

    .line 60
    goto :goto_0

    .line 61
    :catch_0
    nop

    .line 62
    sget-object v0, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 63
    .line 64
    const-string v7, "iFields"

    .line 65
    .line 66
    invoke-virtual {v8, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    invoke-virtual {v0, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 71
    .line 72
    .line 73
    move-result-wide v11

    .line 74
    const-string v7, "sFields"

    .line 75
    .line 76
    invoke-virtual {v8, v7}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    invoke-virtual {v0, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v7

    .line 84
    invoke-static {v11, v12}, Lorg/lsposed/hiddenapibypass/i;->d(J)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_0

    .line 89
    .line 90
    move-wide v7, v11

    .line 91
    goto :goto_0

    .line 92
    :cond_0
    move-wide v14, v11

    .line 93
    move-wide v11, v7

    .line 94
    move-wide v7, v14

    .line 95
    :goto_0
    const/4 v0, 0x6

    .line 96
    new-array v0, v0, [J

    .line 97
    .line 98
    const/4 v13, 0x0

    .line 99
    aput-wide v3, v0, v13

    .line 100
    .line 101
    const/4 v3, 0x1

    .line 102
    aput-wide v1, v0, v3

    .line 103
    .line 104
    const/4 v1, 0x2

    .line 105
    aput-wide v5, v0, v1

    .line 106
    .line 107
    const/4 v1, 0x3

    .line 108
    aput-wide v9, v0, v1

    .line 109
    .line 110
    const/4 v1, 0x4

    .line 111
    aput-wide v7, v0, v1

    .line 112
    .line 113
    const/4 v1, 0x5

    .line 114
    aput-wide v11, v0, v1

    .line 115
    .line 116
    return-object v0
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public static f(JJJ)[J
    .locals 9

    .line 1
    const-class v0, Lorg/lsposed/hiddenapibypass/f;

    .line 2
    .line 3
    const-string v1, "a"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v3, "b"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lf1/a;->q()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-static {v4, v1}, Lorg/lsposed/hiddenapibypass/h;->e(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {}, Lf1/a;->q()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v4, v2}, Lorg/lsposed/hiddenapibypass/h;->e(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-object v4, Lorg/lsposed/hiddenapibypass/i;->a:Lsun/misc/Unsafe;

    .line 40
    .line 41
    invoke-virtual {v4, v1, p0, p1}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    invoke-virtual {v4, v2, p0, p1}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    invoke-virtual {v4, v0, p2, p3}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 50
    .line 51
    .line 52
    move-result-wide p2

    .line 53
    sub-long/2addr v1, v5

    .line 54
    sub-long/2addr v5, p2

    .line 55
    sub-long/2addr v5, v1

    .line 56
    const-string p2, "i"

    .line 57
    .line 58
    invoke-virtual {v0, p2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const-string p3, "j"

    .line 63
    .line 64
    invoke-virtual {v0, p3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    invoke-virtual {p2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lf1/a;->q()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-static {v7, p2}, Lf1/a;->o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {}, Lf1/a;->q()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-static {v7, p3}, Lf1/a;->o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    invoke-virtual {v4, p2, p0, p1}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 91
    .line 92
    .line 93
    move-result-wide v7

    .line 94
    invoke-virtual {v4, p3, p0, p1}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 95
    .line 96
    .line 97
    move-result-wide p0

    .line 98
    invoke-virtual {v4, v0, p4, p5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 99
    .line 100
    .line 101
    move-result-wide p2

    .line 102
    sub-long/2addr p0, v7

    .line 103
    sub-long/2addr v7, p2

    .line 104
    const/4 p2, 0x4

    .line 105
    new-array p2, p2, [J

    .line 106
    .line 107
    const/4 p3, 0x0

    .line 108
    aput-wide v1, p2, p3

    .line 109
    .line 110
    aput-wide v5, p2, v3

    .line 111
    .line 112
    const/4 p3, 0x2

    .line 113
    aput-wide p0, p2, p3

    .line 114
    .line 115
    const/4 p0, 0x3

    .line 116
    aput-wide v7, p2, p0

    .line 117
    .line 118
    return-object p2
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public static varargs g([Ljava/lang/String;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    const-class v2, Ldalvik/system/VMRuntime;

    .line 4
    .line 5
    const-string v3, "getRuntime"

    .line 6
    .line 7
    new-array v4, v1, [Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    invoke-static {v2, v5, v3, v4}, Lorg/lsposed/hiddenapibypass/i;->b(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-class v3, Ldalvik/system/VMRuntime;

    .line 15
    .line 16
    const-string v4, "setHiddenApiExemptions"

    .line 17
    .line 18
    new-array v5, v0, [Ljava/lang/Object;

    .line 19
    .line 20
    aput-object p0, v5, v1

    .line 21
    .line 22
    invoke-static {v3, v2, v4, v5}, Lorg/lsposed/hiddenapibypass/i;->b(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catch_0
    return v1
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
