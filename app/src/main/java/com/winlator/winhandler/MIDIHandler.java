package com.winlator.winhandler;

public class MIDIHandler {
    public MIDIHandler(WinHandler winHandler) {}
    public void outputPortConnect() {}
    public void outputPortDisconnect() {}
    public boolean init() { return true; }
    public void addClient(int port) {}
    public boolean sendShortMsg(byte command, byte channel, byte param1, byte param2) { return false; }
    public void open(final Runnable callback) {}
    public void close() {}
    public void destroy() {}
}
