import socket
import os
import sys

def get_hostname():
    return socket.gethostname() 
print("Hostname:", get_hostname())
print("Current Working Directory:", os.getcwd())
print("Python Executable:", sys.executable) 
print("Python Version:", sys.version)
print("System Path:", sys.path)
print("Environment Variables:", os.environ)
print("User Home Directory:", os.path.expanduser("~"))
print("Platform:", sys.platform)