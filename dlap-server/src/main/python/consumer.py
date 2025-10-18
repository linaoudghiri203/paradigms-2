from pathlib import Path
from zeep import Client

# Load WSDL from local file instead of URL
WSDL = Path("src/main/resources/DLAPService.wsdl").resolve().as_uri()  # file://...

client = Client(WSDL)
dlap = client.service  # works like a local stub

# Request count example
count_response = dlap.getRequestCount("access.log")
val = getattr(count_response, "lines", getattr(count_response, "value", count_response))
print("Request Count:", val)

# Status distribution example
status_response = dlap.getStatusDistribution("access.log")
print("Status Distribution:")
print("200:", getattr(status_response, "c200", 0))
print("400:", getattr(status_response, "c400", 0))
print("500:", getattr(status_response, "c500", 0))
