package org.model.notice;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import me.jessyan.autosize.BuildConfig;
import ve.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NoticeManagerNew {
    private static final String TAG = "NoticeManagerNew";
    private static volatile NoticeManagerNew mIstance;
    private String mChannelName;
    private TextView mChannelTextView;
    private String mLastChannelNotice;
    private String mLastSysNotice;
    private NoteCallback mNoteCallback;
    private volatile NoteService mNoteService;
    private TextView mSysTextView;
    private int tvHideMode = 4;
    private HideTextViewTask mSysTextHideTask = new HideTextViewTask();
    private HideTextViewTask mChannelHideTask = new HideTextViewTask();
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: org.model.notice.NoticeManagerNew.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (NoticeManagerNew.this.mNoteService == null) {
                return;
            }
            int i = message.what;
            if (i != 64) {
                if (i == 96 && NoticeManagerNew.this.mNoteService.hasSystemNote() && NoticeManagerNew.this.mNoteService.hasChannelNote()) {
                    NoteInner channelNote = NoticeManagerNew.this.mNoteService.getChannelNote();
                    String info = channelNote.getInfo();
                    long duration = channelNote.getDuration();
                    if (TextUtils.isEmpty(info) || info.equals(NoticeManagerNew.this.mLastChannelNotice)) {
                        return;
                    }
                    NoticeManagerNew noticeManagerNew = NoticeManagerNew.this;
                    if (noticeManagerNew.setViewVisibility(noticeManagerNew.mChannelTextView, 0)) {
                        NoticeManagerNew.this.mChannelTextView.setText(info);
                        NoticeManagerNew noticeManagerNew2 = NoticeManagerNew.this;
                        noticeManagerNew2.sendHideMesg(noticeManagerNew2.mChannelTextView, NoticeManagerNew.this.mChannelHideTask, duration);
                        NoticeManagerNew.this.mLastChannelNotice = info;
                        return;
                    }
                    return;
                }
                return;
            }
            if (NoticeManagerNew.this.mNoteService.hasSystemNote()) {
                NoteInfo systemNote = NoticeManagerNew.this.mNoteService.getSystemNote();
                String info2 = systemNote.getInfo();
                b.a(NoticeManagerNew.TAG, "systemNote:  " + info2 + "  time : " + systemNote.getDuration() + "   mLastSysNotice : " + NoticeManagerNew.this.mLastSysNotice);
                if (!TextUtils.isEmpty(info2) && !info2.equals(NoticeManagerNew.this.mLastSysNotice)) {
                    long duration2 = systemNote.getDuration();
                    NoticeManagerNew noticeManagerNew3 = NoticeManagerNew.this;
                    if (noticeManagerNew3.setViewVisibility(noticeManagerNew3.mSysTextView, 0)) {
                        if (NoticeManagerNew.this.mNoteCallback != null) {
                            NoticeManagerNew.this.mNoteCallback.changeHomePagePosition(0);
                            NoticeManagerNew.this.mSysTextHideTask.setHideNoteCallback(new HideTextViewTask.HideNoteCallback() { // from class: org.model.notice.NoticeManagerNew.1.1
                                @Override // org.model.notice.NoticeManagerNew.HideTextViewTask.HideNoteCallback
                                public void hideNote(int i2) {
                                    NoticeManagerNew.this.mNoteCallback.changeHomePagePosition(i2);
                                }
                            });
                        }
                        NoticeManagerNew.this.mSysTextView.setText(info2);
                        NoticeManagerNew noticeManagerNew4 = NoticeManagerNew.this;
                        noticeManagerNew4.sendHideMesg(noticeManagerNew4.mSysTextView, NoticeManagerNew.this.mSysTextHideTask, duration2);
                        NoticeManagerNew.this.mLastSysNotice = info2;
                    } else {
                        NoticeManagerNew noticeManagerNew5 = NoticeManagerNew.this;
                        if (noticeManagerNew5.setViewVisibility(noticeManagerNew5.mChannelTextView, 0)) {
                            NoticeManagerNew.this.mChannelTextView.setText(info2);
                            NoticeManagerNew noticeManagerNew6 = NoticeManagerNew.this;
                            noticeManagerNew6.sendHideMesg(noticeManagerNew6.mChannelTextView, NoticeManagerNew.this.mChannelHideTask, duration2);
                            NoticeManagerNew.this.mLastSysNotice = info2;
                        }
                    }
                }
                if (NoticeManagerNew.this.mNoteService.hasChannelNote()) {
                    NoteInner channelNote2 = NoticeManagerNew.this.mNoteService.getChannelNote();
                    String info3 = channelNote2.getInfo();
                    long duration3 = channelNote2.getDuration();
                    b.a(NoticeManagerNew.TAG, "channel :  info  " + info3 + "  time : " + duration3 + "   mLastChannelNotice : " + NoticeManagerNew.this.mLastChannelNotice);
                    if (TextUtils.isEmpty(info3) || info3.equals(NoticeManagerNew.this.mLastChannelNotice)) {
                        return;
                    }
                    NoticeManagerNew noticeManagerNew7 = NoticeManagerNew.this;
                    if (noticeManagerNew7.setViewVisibility(noticeManagerNew7.mChannelTextView, 0)) {
                        NoticeManagerNew.this.mChannelTextView.setText(info3);
                        NoticeManagerNew noticeManagerNew8 = NoticeManagerNew.this;
                        noticeManagerNew8.sendHideMesg(noticeManagerNew8.mChannelTextView, NoticeManagerNew.this.mChannelHideTask, duration3);
                        NoticeManagerNew.this.mLastChannelNotice = info3;
                    }
                }
            }
        }
    };

    static class HideTextViewTask implements Runnable {
        private HideNoteCallback mHideNoteCallback;
        private TextView mTv;
        private int mTvHideMode;

        public interface HideNoteCallback {
            void hideNote(int i);
        }

        HideTextViewTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextView textView = this.mTv;
            if (textView != null) {
                textView.setVisibility(this.mTvHideMode);
                HideNoteCallback hideNoteCallback = this.mHideNoteCallback;
                if (hideNoteCallback != null) {
                    hideNoteCallback.hideNote(this.mTvHideMode);
                }
            }
        }

        public void setHideNoteCallback(HideNoteCallback hideNoteCallback) {
            this.mHideNoteCallback = hideNoteCallback;
        }

        void setTextView(TextView textView, int i) {
            this.mTv = textView;
            this.mTvHideMode = i;
        }
    }

    public interface NoteCallback {
        void changeHomePagePosition(int i);
    }

    public static NoticeManagerNew getInstance() {
        if (mIstance == null) {
            synchronized (NoticeManagerNew.class) {
                if (mIstance == null) {
                    mIstance = new NoticeManagerNew();
                }
            }
        }
        return mIstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHideMesg(TextView textView, HideTextViewTask hideTextViewTask, long j) {
        hideTextViewTask.setTextView(textView, this.tvHideMode);
        this.mHandler.removeCallbacks(hideTextViewTask);
        if (j > 0) {
            this.mHandler.postDelayed(hideTextViewTask, j * 1000);
            b.a("NoticeTextView", "sendHideMesg:");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setViewVisibility(View view, int i) {
        if (view != null) {
            b.a("NoticeTextView", "visibility:" + i);
            view.setVisibility(i);
        }
        return view != null;
    }

    public void closeNotice() {
        if (this.mNoteService != null) {
            this.mNoteService.NoticeClose();
            this.mNoteService = null;
            this.mHandler.removeCallbacksAndMessages(null);
            this.mSysTextView = null;
            this.mChannelTextView = null;
            this.mLastSysNotice = BuildConfig.FLAVOR;
            this.mLastChannelNotice = BuildConfig.FLAVOR;
            this.mChannelName = BuildConfig.FLAVOR;
        }
    }

    public NoticeManagerNew setChannelName(String str) {
        this.mChannelName = str;
        this.mLastChannelNotice = BuildConfig.FLAVOR;
        setViewVisibility(this.mChannelTextView, this.tvHideMode);
        if (this.mNoteService != null) {
            this.mNoteService.setChannelName(this.mChannelName);
            this.mNoteService.CheckChannelNote(this.mChannelName);
            this.mHandler.sendEmptyMessage(96);
        }
        return this;
    }

    public NoticeManagerNew setChannelTextView(TextView textView, String str) {
        this.mChannelTextView = textView;
        setChannelName(str);
        return this;
    }

    public void setNoteCallback(NoteCallback noteCallback) {
        this.mNoteCallback = noteCallback;
    }

    public NoticeManagerNew setSysTextView(TextView textView) {
        this.mSysTextView = textView;
        return this;
    }

    public NoticeManagerNew setTvHidMode(int i) {
        if (i == 8 || i == 0 || i == 4) {
            this.tvHideMode = i;
        } else {
            b.a(TAG, "tvHideMode user default !!");
        }
        return this;
    }

    public NoticeManagerNew start(String str, int i, String str2, String str3, String str4) {
        if (this.mNoteService == null) {
            synchronized (this) {
                if (this.mNoteService == null) {
                    this.mNoteService = new NoteService(-1, str, i, str2, str3, str4, this.mHandler);
                    this.mNoteService.setChannelName(this.mChannelName);
                }
            }
        }
        return this;
    }

    private NoticeManagerNew() {
    }
}
