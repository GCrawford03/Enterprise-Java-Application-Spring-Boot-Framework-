C. Changes made to mainscreen.html
- updated line 14 - title
- updated line 18 - 20 - updated h1 naming - added container and bootstrap formating
- updated line 22 - changed h2 naming
- updated line 54 - changed h2 naming
- updated line 31 - 32 & 68 - changed button color formating and updated naming

D. Created aboutUs.html and changes made
- added bootstrap formating.
- line 11 - added button to return to homescreen.
- line 16 - 21 - created about us information text.

Changes made to MainScreenControllerr.java
- updated line 55-59 - added getmapping redirect to aboutUs page.

changes made to mainscreen.html
-added line 21-23 - created button to aboutUs page

E. Updated BootStrapData.java
- added line 42 - 81 - added 5 parts to parts repository. 3 outsourced parts and 2 inhouse parts

- added line 83 - 95 - add 5 products to product repository.

updated application.properties
line 6 - updated datasource url to CrawfordDatabase_2

F. Updated mainscreen.html
- line 89 - added buy now button

Updated AddProductController.java
-lines 176 - 191 added buyProductNow getmapping method tha redirects to either Failure.html or Success.html and removes product inventory count.

Created Failure.html
created Success.html

G. Updated Part.java
- line 23 added @ValidInventoryParts call
- lines 34 - 37 - added minInv and maxInv variables
- lines 99 -115 - added getters and setters for min and max inventory.

Updated mainscreen.html
- lines 42 - 43 and 52-53 added minInv and maxInv to parts table

Updated BootstrapData.java
- added min and max to each sample part inventory.

updated application.properties
- Renamed the file the persistent storage is saved to.

OutsourcedPartForm.html & InhousePartForm.html
- lines 24 - 39 - added minInv and maxInv form fields and created error message field

Created InventoryValidator.java and ValidInventoryParts.java files.

H. EnufPartsValidator.java updated
-lines 36-42 added validation errors

I. DemoApplicationTests.java
- lines 5-63 created to unit tests.
- Lines 129 - 164 - added 4 tests to test Maximum and minimum fields.


J. Remove the class files for any unused validators in order to clean your code.
removed unused validator classes.
removed - DeletePartValidator.java
removed - ValidDeletePart.java

  parent 017c4915
  Branches
  working_branch
  No related tags found
  No related merge requests found
  15 files
+
0
−
39
Files
15
Search (e.g. *.vue) (F)

src/main/java/c
‎om/example/demo‎

boot
‎strap‎
BootStrap
‎Data.java‎
+0 -9

contr
‎ollers‎
AddInhousePart
‎Controller.java‎
+0 -4
AddOutsourcedPar
‎tController.java‎
+0 -5
AddPartCont
‎roller.java‎
+0 -2
MainScreenCon
‎trollerr.java‎
+0 -2

dom
‎ain‎
Part
‎.java‎
+0 -1
Produc
‎t.java‎
+0 -1

reposi
‎tories‎
PartRepos
‎itory.java‎
+0 -1

ser
‎vice‎
InhousePart
‎Service.java‎
+0 -2
InhousePartSe
‎rviceImpl.java‎
+0 -2
PartServ
‎ice.java‎
+0 -1
PartServic
‎eImpl.java‎
+0 -1
ProductServ
‎iceImpl.java‎
+0 -2

valid
‎ators‎
InventoryVa
‎lidator.java‎
+0 -3
PriceProductV
‎alidator.java‎
+0 -3

src/main/java/com/example/demo/bootstrap/BootStrapData.java
+0
−9
Original line number	Diff line number	Diff line

@@ -2,21 +2,12 @@ package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
*

src/main/java/com/example/demo/controllers/AddInhousePartController.java
+0
−4
Original line number	Diff line number	Diff line
package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.Part;
import com.example.demo.service.InhousePartService;
import com.example.demo.service.InhousePartServiceImpl;
import com.example.demo.service.PartService;
import com.example.demo.service.PartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

@@ -14,7 +11,6 @@ import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;


src/main/java/com/example/demo/controllers/AddOutsourcedPartController.java
+0
−5
Original line number	Diff line number	Diff line
package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.PartService;
import com.example.demo.service.PartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

@@ -15,7 +11,6 @@ import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;


src/main/java/com/example/demo/controllers/AddPartController.java
+0
−2
Original line number	Diff line number	Diff line

@@ -3,13 +3,11 @@ package com.example.demo.controllers;
import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.repositories.PartRepository;
import com.example.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

src/main/java/com/example/demo/controllers/MainScreenControllerr.java
+0
−2
Original line number	Diff line number	Diff line

@@ -2,8 +2,6 @@ package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.data.repository.query.Param;

src/main/java/com/example/demo/domain/Part.java
+0
−1
Original line number	Diff line number	Diff line
package com.example.demo.domain;

import com.example.demo.validators.ValidDeletePart;
import com.example.demo.validators.ValidEnufParts;
import com.example.demo.validators.ValidInventoryParts;

import javax.persistence.*;

src/main/java/com/example/demo/domain/Product.java
+0
−1
Original line number	Diff line number	Diff line
package com.example.demo.domain;

import com.example.demo.validators.ValidEnufParts;
import com.example.demo.validators.ValidInventoryParts;
import com.example.demo.validators.ValidProductPrice;

import javax.persistence.*;

src/main/java/com/example/demo/repositories/PartRepository.java
+0
−1
Original line number	Diff line number	Diff line
package com.example.demo.repositories;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


src/main/java/com/example/demo/service/InhousePartService.java
+0
−2
Original line number	Diff line number	Diff line
package com.example.demo.service;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;

import java.util.List;


src/main/java/com/example/demo/service/InhousePartServiceImpl.java
+0
−2
Original line number	Diff line number	Diff line
package com.example.demo.service;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


src/main/java/com/example/demo/service/PartService.java
+0
−1
Original line number	Diff line number	Diff line
package com.example.demo.service;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;

import java.util.List;


src/main/java/com/example/demo/service/PartServiceImpl.java
+0
−1
Original line number	Diff line number	Diff line
package com.example.demo.service;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.PartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

src/main/java/com/example/demo/service/ProductServiceImpl.java
+0
−2
Original line number	Diff line number	Diff line
package com.example.demo.service;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

src/main/java/com/example/demo/validators/InventoryValidator.java
+0
−3
Original line number	Diff line number	Diff line
package com.example.demo.validators;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;


src/main/java/com/example/demo/validators/PriceProductValidator.java
+0
−3
Original line number	Diff line number	Diff line

@@ -2,9 +2,6 @@ package com.example.demo.validators;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.InhousePartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
