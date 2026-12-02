# Build order

`Accounts` and `Auth` depend on the local Maven artifacts `ExceptionHandler` and `CommonSecurity`.

Before building `Accounts` (or `Auth`), build and install both modules locally:

```bash
cd ExceptionHandler && mvn clean install && cd ..
cd CommonSecurity  && mvn clean install && cd ..
cd Accounts        && mvn clean package
```

Both `Auth` and `Accounts` need the same `JWT_SECRET` environment variable
(at least 32 characters). Auth signs tokens with it and Accounts verifies them.

in this poject i will create a application that will
help sellers and buyers of warhouse space connect
with each other, where there will be a ads from the sellers
and buyers can contact the seller about it

they will use inco tearms for the transpotation of the goods
between the two parties which i have decide to use are EXW CIP DDP DAP
these are in the data base already  where i was think that cost will be
relative to who has most time being resposible for the goods most of the
travle like in exw they buyer has the respobility all the way so it will
more expesive will DDP and DAP it will cost less for seller since they
take all resosiblity for the trasport.

I think that i need to add a serete seller and buyer modules as per
sap.com, This is due to a lowering of mix up between sellers and buyer
ID for a company.

need to add routes(think of something like vue.js) this so that i can
test it in insomina to make sure that it will work as intented.

frontend might be made in vscode or here dont know